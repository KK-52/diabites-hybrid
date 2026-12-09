package com.example.diabetes;
import jakarta.validation.constraints.*;
public class PatientInput {
@NotBlank @Size(max=100) private String patientLabel;
@DecimalMin("0") @DecimalMax("20") private double pregnancies;
@DecimalMin("0") @DecimalMax("300") private double glucose;
@DecimalMin("0") @DecimalMax("200") private double bloodPressure;
@DecimalMin("0") @DecimalMax("100") private double skinThickness;
@DecimalMin("0") @DecimalMax("1000") private double insulin;
@DecimalMin("0") @DecimalMax("100") private double bmi;
@DecimalMin("0") @DecimalMax("5") private double diabetesPedigreeFunction;
@DecimalMin("1") @DecimalMax("120") private double age;
public String getPatientLabel(){return patientLabel;} public void setPatientLabel(String v){patientLabel=v;}
public double getPregnancies(){return pregnancies;} public void setPregnancies(double v){pregnancies=v;}
public double getGlucose(){return glucose;} public void setGlucose(double v){glucose=v;}
public double getBloodPressure(){return bloodPressure;} public void setBloodPressure(double v){bloodPressure=v;}
public double getSkinThickness(){return skinThickness;} public void setSkinThickness(double v){skinThickness=v;}
public double getInsulin(){return insulin;} public void setInsulin(double v){insulin=v;}
public double getBmi(){return bmi;} public void setBmi(double v){bmi=v;}
public double getDiabetesPedigreeFunction(){return diabetesPedigreeFunction;} public void setDiabetesPedigreeFunction(double v){diabetesPedigreeFunction=v;}
public double getAge(){return age;} public void setAge(double v){age=v;}}
