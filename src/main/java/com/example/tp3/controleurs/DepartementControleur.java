package com.example.tp3.controleurs;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.tp3.dto.DepartementDTO;
import com.example.tp3.entities.Departement;
import com.example.tp3.services.DepartementService;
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
@RequestMapping("/departements")
public class DepartementControleur {
    @Autowired
    private DepartementService departementService;

    /**
     * Extrait la liste de toute les villes
     * 
     * @return - List<DepartementDTO>
     */
    @GetMapping
    public List<DepartementDTO> getDepartements() {
        return departementService.extractDepartements();
    }

    /**
     * Extrait une departement à l'aide de son Id
     * 
     * @param id
     * @return - ResponseEntity<DepartementDTO>
     * @throws DepartementNotFoundException
     */
    @GetMapping("/{id}")
    public ResponseEntity<DepartementDTO> getDepartement(@PathVariable String id) {
        int parsedId = Integer.parseInt(id);
        return ResponseEntity.ok(departementService.extractDepartement(parsedId));
    }

    /**
     * Extrait une departement à l'aide de son Id
     * 
     * @param id
     * @return - ResponseEntity<DepartementDTO>
     * @throws DepartementNotFoundException
     */
    @GetMapping("/infos/{id}")
    public ResponseEntity getDepartementInfo(@PathVariable String id) {
        int parsedId = Integer.parseInt(id);
        DepartementDTO departement = departementService.extractDepartement(parsedId);
        return ResponseEntity.ok(departement);
    }

    @GetMapping("/fiche/{id}")
    public void getFicheDepartement(@PathVariable String id, HttpServletResponse response)
            throws IOException, DocumentException {
        int parsedId = Integer.parseInt(id);
        DepartementDTO departement = departementService.extractDepartement(parsedId);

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

        table.addCell(new PdfPCell(new Phrase(String.valueOf(departement.getId()))));
        table.addCell(new PdfPCell(new Phrase(departement.getNom())));
        table.addCell(new PdfPCell(new Phrase(String.valueOf(departement.getCode()))));

        document.add(table);
        document.close();
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<DepartementDTO>> getDepartementsFromSuffix(@RequestParam(required = false) String suffix,
            @RequestParam(required = false) int min, @RequestParam(required = false) int max) {
        return ResponseEntity.ok(departementService.extractDepartements(suffix, min, max));
    }

    @PostMapping("/create")
    public ResponseEntity<List<Departement>> insertDepartement(@RequestBody Departement departement) {
        return ResponseEntity.ok(departementService.insertDepartement(departement));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<List<Departement>> updateDepartement(@PathVariable String id, @RequestBody Departement updatedDepartement) {
        int idDepartement = Integer.parseInt(id);
        return ResponseEntity.ok(departementService.modifierDepartement(idDepartement, updatedDepartement));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<List<Departement>> deleteDepartement(@PathVariable String id) {
        int idDepartement = Integer.parseInt(id);
        return ResponseEntity.ok(departementService.supprimerDepartement(idDepartement));
    }
}
