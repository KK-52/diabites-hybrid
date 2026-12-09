package com.example.diabetes;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="prediction_history") public class PredictionRecord {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String patientLabel;
private double pregnancies,glucose,bloodPressure,skinThickness,insulin,bmi,diabetesPedigreeFunction,age;
private String prediction; private double riskProbability; private String modelMode; private LocalDateTime createdAt;
@PrePersist void created(){createdAt=LocalDateTime.now();}
public Long getId(){return id;} public String getPatientLabel(){return patientLabel;} public void setPatientLabel(String v){patientLabel=v;}
public double getPregnancies(){return pregnancies;} public void setPregnancies(double v){pregnancies=v;} public double getGlucose(){return glucose;} public void setGlucose(double v){glucose=v;}
public double getBloodPressure(){return bloodPressure;} public void setBloodPressure(double v){bloodPressure=v;} public double getSkinThickness(){return skinThickness;} public void setSkinThickness(double v){skinThickness=v;}
public double getInsulin(){return insulin;} public void setInsulin(double v){insulin=v;} public double getBmi(){return bmi;} public void setBmi(double v){bmi=v;}
public double getDiabetesPedigreeFunction(){return diabetesPedigreeFunction;} public void setDiabetesPedigreeFunction(double v){diabetesPedigreeFunction=v;} public double getAge(){return age;} public void setAge(double v){age=v;}
public String getPrediction(){return prediction;} public void setPrediction(String v){prediction=v;} public double getRiskProbability(){return riskProbability;} public void setRiskProbability(double v){riskProbability=v;} public String getModelMode(){return modelMode;} public void setModelMode(String v){modelMode=v;} public LocalDateTime getCreatedAt(){return createdAt;}}
