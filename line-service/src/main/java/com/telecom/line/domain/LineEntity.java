package com.telecom.line.domain;
import jakarta.persistence.*;
@Entity @Table(name="lines") public class LineEntity {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true) private String lineRef; @Column(nullable=false) private String subscriberRef; @Column(nullable=false) private String status;
public Long getId(){return id;} public String getLineRef(){return lineRef;} public void setLineRef(String v){lineRef=v;} public String getSubscriberRef(){return subscriberRef;} public void setSubscriberRef(String v){subscriberRef=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
