package com.dhasatra.multipleds.entity.ft;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(schema = "remit", name = "processsetting")
@Getter @Setter
public class ProcessSetting
{
	@Id
	@Column(name = "name")
	private String name;
	
    @Column(name = "mainroute")
    private String mainRoute;
    
    @Column(name = "reprocess1")
    private String reprocess1;
    
    @Column(name = "reprocess2")
    private String reprocess2;
    
    @Column(name = "reprocess3")
    private String reprocess3;
    
    @Column(name = "reprocess4")
    private String reprocess4;
    
    @Column(name = "reprocess5")
    private String reprocess5;
    
    @Column(name = "reprocess6")
    private String reprocess6;
    
    @Column(name = "reprocess7")
    private String reprocess7;
    
    @Column(name = "reprocess8")
    private String reprocess8;
    
    @Column(name = "reprocess9")
    private String reprocess9;
    
    @Column(name = "online")
    private boolean online = false;
    
    @Column(name = "skn")
    private boolean skn = false;
    
    @Column(name = "rtgs")
    private boolean rtgs = false;
    
}