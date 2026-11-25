package com.example.tp3;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.tp3.dao.VilleDAO;
import com.example.tp3.entities.Departement;
import com.example.tp3.entities.Ville;
import com.example.tp3.services.VilleService;

@ActiveProfiles("test")
@SpringBootTest(classes = Tp3ApplicationTests.class)
@AutoConfigureMockMvc
class Tp3ApplicationTests {
	@Autowired
	private MockMvc mockMvc;
	@MockitoBean
	private VilleService villeService;
	@MockitoBean
	private VilleDAO VilleDAO;

	@Test
	void contextLoads() {
	}

	@Test
	void extraireToutes() {
		Mockito.when(VilleDAO.getVilles()).thenReturn(List.of(new Ville("Angers", 142000)));
		Iterable<Ville> villes = villeService.extractVilles();
		System.out.println("===================");
		System.out.println(villes);
		System.out.println("===================");
		assertTrue(villes.iterator().hasNext());
	}

	@Test
	void getAllVilles() throws Exception {
		Ville v = new Ville("Angers", 142000);
		v.setDepartement(new Departement("Maine-et-Loire", 49));
		// when(villeRepository.findAll()).thenReturn(List.of(v));
		// this.mockMvc.perform(MockMvcRequestBuilders.get("/villes"))
		// 		.andDo(print())
		// 		.andExpect(status().isOk())
		// 		.andExpect(content().string(containsString("Angers")));
	}

	@Test
	void insertVilleKo() throws Exception {
		Ville v = new Ville("", 23);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/villes/create")
				.content(v.toJson())
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Les villes créées doivent avoir au moin 10 habs et 2 lettres"));
	}

	@Test
	void insertVilleOk() throws Exception {
		Ville v = new Ville("aze", 23);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/villes/create")
				.content(v.toJson())
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(content().string("aze"));
				// .andExpect(content());// .string("Les villes créées doivent avoir au moin 10 habs et 2 lettres"));
	}
	
	@Test
	void deleteVilleKo() throws Exception {
		Ville v = new Ville("", 23);
		this.mockMvc.perform(MockMvcRequestBuilders.post("/villes/create")
				.content(v.toJson())
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isBadRequest())
				.andExpect(content().string("Les villes créées doivent avoir au moin 10 habs et 2 lettres"));
	}
}
