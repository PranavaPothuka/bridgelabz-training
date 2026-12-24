package com.capgemini.training.programmingelement;


class EarthVolume {
    public static void main(String[] args) {

        double radiusInKm = 6378;
        double pi = 3.141592653589793;
        double conversionFactor = 1.6;

        double volumeInKm = (4.0 / 3.0) * pi *
                radiusInKm * radiusInKm * radiusInKm;

        double radiusInMiles = radiusInKm / conversionFactor;

        double volumeInMiles = (4.0 / 3.0) * pi *
                radiusInMiles * radiusInMiles *
                radiusInMiles;

        System.out.println("The volume of earth in cubic kilometers is " +
                volumeInKm +
                " and cubic miles is " + volumeInMiles);
    }
}
