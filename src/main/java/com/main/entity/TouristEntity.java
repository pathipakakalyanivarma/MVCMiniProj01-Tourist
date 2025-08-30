package com.main.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@Table(name="Tourist_RrestAPI")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class TouristEntity {
	
	@Id
	@SequenceGenerator(name="seq1", sequenceName = "gen_tourist" ,initialValue = 101,allocationSize = 1)
	@GeneratedValue(generator = "seq1", strategy = GenerationType.SEQUENCE)
	private Integer id;
	@Column(length = 30)
	@NonNull
	private String name;
	@Column(length = 30)
	@NonNull
	private String gender;
	@Column(length = 30)
	@NonNull
	private String email;
	@Column(length = 30)
	@NonNull
	private String phNo;
	@Column(length = 30)
	@NonNull
	private String passportNo;
	@Column(length = 30)
	@NonNull
	private String country;
	@NonNull
	private Double budget;
	@NonNull
	private Integer travelpackage;
	@NonNull
	//@Column(name = "passport_required") 
	private boolean passportrequired;
	@Column(updatable = false)
	@CreationTimestamp
	private LocalDateTime Time;
	

}
