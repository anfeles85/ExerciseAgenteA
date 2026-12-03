/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.model;


/**
 * Fecha: 02/12/2026
 * @author afescobarv
 * Objetivo: modelo lote de engorde
 */
public class FatteningLot {
    private int id;
    private String lotCode;
    private String birthdate;
    private int density;
    private int initialNumber;
    private int finalNumber;
    private double initialWeight;
    private Line line;
    private Shed shed;
    
    public FatteningLot() {
    }

    public FatteningLot(int id, String lotCode, String birthdate, int density, int initialNumber, int finalNumber, double initialWeight, Line line, Shed shed) {
        this.id = id;
        this.lotCode = lotCode;
        this.birthdate = birthdate;
        this.density = density;
        this.initialNumber = initialNumber;
        this.finalNumber = finalNumber;
        this.initialWeight = initialWeight;
        this.line = line;
        this.shed = shed;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLotCode() {
        return lotCode;
    }

    public void setLotCode(String lotCode) {
        this.lotCode = lotCode;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public int getDensity() {
        return density;
    }

    public void setDensity(int density) {
        this.density = density;
    }

    public int getInitialNumber() {
        return initialNumber;
    }

    public void setInitialNumber(int initialNumber) {
        this.initialNumber = initialNumber;
    }

    public int getFinalNumber() {
        return finalNumber;
    }

    public void setFinalNumber(int finalNumber) {
        this.finalNumber = finalNumber;
    }

    public double getInitialWeight() {
        return initialWeight;
    }

    public void setInitialWeight(double initialWeight) {
        this.initialWeight = initialWeight;
    }

    public Line getLine() {
        return line;
    }

    public void setLine(Line line) {
        this.line = line;
    }

    public Shed getShed() {
        return shed;
    }

    public void setShed(Shed shed) {
        this.shed = shed;
    }

    @Override
    public String toString() {
        return String.valueOf(lotCode);
    }    
}
