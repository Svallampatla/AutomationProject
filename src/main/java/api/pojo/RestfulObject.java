package api.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RestfulObject {
    private String id;
    private String name;
    private String createdAt;
    private Map<String, Object> data;

    public RestfulObject() {}

    public RestfulObject(String name, Map<String, Object> data) {
        this.name = name;
        this.data = data;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public Map<String, Object> getData() {
        return data;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}