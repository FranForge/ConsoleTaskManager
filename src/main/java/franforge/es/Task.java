package franforge.es;

import java.time.LocalDate;

public class Task
{
    String id;
    public String getId() { return  id; }

    String name;
    public String getName() { return name; }
    public void setName(String name){ this.name = name; }

    String description;
    public String getDescription() { return  description; }
    public void setDescription(String description) { this.description = description; }

    LocalDate createdDate;
    public LocalDate getCreatedDate() { return  createdDate; }

    public Task(String id, String name, LocalDate createdDate)
    {
        this.id = id;
        this.name = name;
        this.createdDate = createdDate;
    }
}
