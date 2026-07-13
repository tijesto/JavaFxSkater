package hr.algebra.projekt2.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import hr.algebra.projekt2.moduls.Brand;
import hr.algebra.projekt2.repositories.BrandRepository;

import java.util.ArrayList;
import java.util.List;

public class JsonParserUtil {
    private JsonParserUtil() {
    }
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static List<Brand> parseJson(String json){

        try {
            JsonNode root = MAPPER.readTree(json);
            List<Brand> brands = new ArrayList<>();

            for(JsonNode node : root){
                Brand brand = new Brand();
                brand.setName(node.get("naziv").asText());
                brand.setType(node.get("tip_opreme").asText());
                brands.add(brand);
            }

            return brands;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
