package pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class postRequestBody
{
    private String name;
    private String job;
    private List<String> Languages;
    private List<cityRequest> cityRequestBody;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public List<String> getLanguages() {
        return Languages;
    }

    public void setLanguages(List<String> languages) {
        Languages = languages;
    }

    public List<cityRequest> getCityRequestBody() {
        return cityRequestBody;
    }

    public void setCityRequestBody(List<cityRequest> cityRequestBody) {
        this.cityRequestBody = cityRequestBody;
    }
}
