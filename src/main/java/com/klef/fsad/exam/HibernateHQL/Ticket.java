package com.klef.fsad.exam.HibernateHQL;

import java.util.Date;

@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "status")
    private String status;

    @Column(name = "description")
    private String description;

    @Column(name = "priority")
    private String priority;

    public Ticket() {}

    public Ticket(String name, Date date, String status, String description, String priority) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.description = description;
        this.priority = priority;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    @Override
    public String toString() {
        return "Ticket [id=" + id + ", name=" + name + ", date=" + date +
               ", status=" + status + ", description=" + description +
               ", priority=" + priority + "]";
    }
}