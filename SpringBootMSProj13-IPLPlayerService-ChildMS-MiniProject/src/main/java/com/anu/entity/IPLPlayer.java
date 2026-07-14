package com.anu.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@SuppressWarnings("serial")
@Entity
@Setter
@Getter
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
@Table(name="MS_IPL_PLAYER_INFO")
public class IPLPlayer implements Serializable
{
	@Id
	@SequenceGenerator(name="gen1",sequenceName = "PID_SEQ",initialValue = 1,allocationSize = 1)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
    private Integer pid;
    
    @Column(length=20)
    @NonNull
    private String pname;
    
    private Integer age;
    
    @Column(length=20)
    @NonNull
    private String role;
    
    @NonNull
    @ManyToOne(targetEntity = IPLTeam.class,cascade = CascadeType.MERGE,fetch = FetchType.EAGER)
    @JoinColumn(name="t_id",referencedColumnName = "teamid")
    private IPLTeam team;
    
    //metadata properties
    
    @Version
    private Integer updateCount;
    
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdOn;
    
    @UpdateTimestamp
    @Column(insertable = false)
    private LocalDateTime lastUpdatedOn;
    
    @Column(length=20,updatable = false)
    private String createdBy;
    
    @Column(length=20,insertable = false)
    private String updatedBy;
    
    @Column(length=20)
    private String active_SW="active";
    
    
	@Override
	public String toString() {
		return "IPLPlayer [pid=" + pid + ", pname=" + pname + ", age=" + age + ", role=" + role + "]";
	}
    
    
}
