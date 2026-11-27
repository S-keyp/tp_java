package com.example.tp3.controleurs;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.tp3.dto.VilleDTO;
import com.example.tp3.entities.Ville;
import com.example.tp3.exceptions.VilleInsertionException;
import com.example.tp3.exceptions.VilleNotFoundException;
import com.example.tp3.services.VilleService;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/villes")
public class VilleControleur {
    @Autowired
    VilleService villeService;

    /**
     * Extrait la liste de toute les villes
     * 
     * @return - List<Ville>
     */
    @Secured({ "ROLE_USER", "ROLE_ADMIN" })
    @GetMapping
    public List<VilleDTO> getVilles() {
        return villeService.extractVilles();
    }

    /**
     * Extrait une ville à l'aide de son Id
     * 
     * @param id
     * @return - ResponseEntity<Ville>
     * @throws VilleNotFoundException
     */
    @Secured({ "ROLE_USER", "ROLE_ADMIN" })
    @GetMapping("/{id}")
    public ResponseEntity<VilleDTO> getVille(@PathVariable String id) throws VilleNotFoundException {
        int parsedId = Integer.parseInt(id);
        return ResponseEntity.ok(villeService.extractVille(parsedId));
    }

    /**
     * Extrait une ville à l'aide de son Id
     * 
     * @param id
     * @return - ResponseEntity<Ville>
     * @throws VilleNotFoundException
     */
    @Secured({ "ROLE_USER", "ROLE_ADMIN" })
    @GetMapping("/infos/{id}")
    public ResponseEntity<VilleDTO> getVilleInfo(@PathVariable String id) throws VilleNotFoundException {
        int parsedId = Integer.parseInt(id);
        VilleDTO ville = villeService.extractVille(parsedId);
        return ResponseEntity.ok(ville);
    }

    @Secured({ "ROLE_USER", "ROLE_ADMIN" })
    @GetMapping("/fiche/{id}")
    public void getFicheVille(@PathVariable String id, HttpServletResponse response)
            throws IOException, DocumentException, VilleNotFoundException {
        int parsedId = Integer.parseInt(id);
        VilleDTO ville = villeService.extractVille(parsedId);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"fichier.pdf\"");

        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());
        document.open();
        document.addTitle("Fiche");

        Font font = FontFactory.getFont(FontFactory.HELVETICA, 16, Font.BOLD, new BaseColor(255, 0, 0));
        document.add(new Paragraph("COUCOU", font));

        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100);
        table.setWidths(new float[] { 150f, 150f, 150f });

        table.addCell(new PdfPCell(new Phrase("id")));
        table.addCell(new PdfPCell(new Phrase("Name")));
        table.addCell(new PdfPCell(new Phrase("Population")));

        table.addCell(new PdfPCell(new Phrase(String.valueOf(ville.getId()))));
        table.addCell(new PdfPCell(new Phrase(ville.getNom())));
        table.addCell(new PdfPCell(new Phrase(String.valueOf(ville.getPopulation()))));

        document.add(table);
        document.close();
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<VilleDTO>> getVillesFromSuffix(@RequestParam(required = false) String suffix,
            @RequestParam(required = false) int min, @RequestParam(required = false) int max) {
        return ResponseEntity.ok(villeService.extractVilles(suffix, min, max));
    }

    @Secured({ "ROLE_ADMIN" })
    @PostMapping("/create")
    public ResponseEntity insertVille(@RequestBody Ville ville) throws VilleInsertionException {
        try {
            return ResponseEntity.ok(villeService.insertVille(ville));
        } catch (VilleInsertionException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Secured({ "ROLE_ADMIN" })
    @PutMapping("/update/{id}")
    public ResponseEntity<List<Ville>> updateVille(@PathVariable String id, @RequestBody Ville updatedVille)
            throws VilleNotFoundException {
        int idVille = Integer.parseInt(id);
        return ResponseEntity.ok(villeService.modifierVille(idVille, updatedVille));
    }

    @Secured({ "ROLE_ADMIN" })
    @DeleteMapping("delete/{id}")
    public ResponseEntity<List<Ville>> deleteVille(@PathVariable String id)
            throws VilleInsertionException, VilleNotFoundException {
        int idVille = Integer.parseInt(id);
        return ResponseEntity.ok(villeService.supprimerVille(idVille));
    }
}
