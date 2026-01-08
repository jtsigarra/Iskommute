package lrt;

public final class LRTStations {

    private LRTStations() {} // prevent instantiation

    public static void setupSouthbound(Track sbTrack, Depot drSantosDepot) {

        sbTrack.addStation(new Station("Fernando Poe Jr.", 0.000));
        sbTrack.addStation(new Station("Balintawak", 1.870));
        sbTrack.addStation(new Station("Monumento", 4.120));
        sbTrack.addStation(new Station("5th Avenue", 5.207));
        sbTrack.addStation(new Station("R. Papa", 6.161));
        sbTrack.addStation(new Station("Abad Santos", 6.821));
        sbTrack.addStation(new Station("Blumentritt", 7.748));
        sbTrack.addStation(new Station("Tayuman", 8.419));
        sbTrack.addStation(new Station("Bambang", 9.037));
        sbTrack.addStation(new Station("Doroteo Jose", 9.685));
        sbTrack.addStation(new Station("Carriedo", 10.370));
        sbTrack.addStation(new Station("Central Terminal", 11.095));
        sbTrack.addStation(new Station("United Nations", 12.309));
        sbTrack.addStation(new Station("Pedro Gil", 13.063));
        sbTrack.addStation(new Station("Quirino", 13.857));
        sbTrack.addStation(new Station("Vito Cruz", 14.684));
        sbTrack.addStation(new Station("Gil Puyat", 15.745));
        sbTrack.addStation(new Station("Libertad", 16.475));
        sbTrack.addStation(new Station("EDSA", 17.485));
        sbTrack.addStation(new Station("Baclaran", 18.073));
        sbTrack.addStation(new Station("Redemptorist-Aseana", 18.942));
        sbTrack.addStation(new Station("MIA Road", 20.245));
        sbTrack.addStation(new Station("PITX", 21.386));
        sbTrack.addStation(new Station("Ninoy Aquino Avenue", 22.779));
        sbTrack.addStation(new Station("Dr. Santos", 24.425));

        sbTrack.addStation(new Station("North Track Switch",sbTrack.getTotalLengthKm(),drSantosDepot));
    }

    public static void setupNorthbound(Track nbTrack, Depot fpjDepot) {

        nbTrack.addStation(new Station("Dr. Santos", 0.000));
        nbTrack.addStation(new Station("Ninoy Aquino Avenue", 1.646));
        nbTrack.addStation(new Station("PITX", 3.039));
        nbTrack.addStation(new Station("MIA Road", 4.180));
        nbTrack.addStation(new Station("Redemptorist-Aseana", 5.483));
        nbTrack.addStation(new Station("Baclaran", 6.352));
        nbTrack.addStation(new Station("EDSA", 6.940));
        nbTrack.addStation(new Station("Libertad", 7.950));
        nbTrack.addStation(new Station("Gil Puyat", 8.680));
        nbTrack.addStation(new Station("Vito Cruz", 9.741));
        nbTrack.addStation(new Station("Quirino", 10.568));
        nbTrack.addStation(new Station("Pedro Gil", 11.362));
        nbTrack.addStation(new Station("United Nations", 12.116));
        nbTrack.addStation(new Station("Central Terminal", 13.330));
        nbTrack.addStation(new Station("Carriedo", 14.055));
        nbTrack.addStation(new Station("Doroteo Jose", 14.740));
        nbTrack.addStation(new Station("Bambang", 15.388));
        nbTrack.addStation(new Station("Tayuman", 16.006));
        nbTrack.addStation(new Station("Blumentritt", 16.677));
        nbTrack.addStation(new Station("Abad Santos", 17.604));
        nbTrack.addStation(new Station("R. Papa", 18.264));
        nbTrack.addStation(new Station("5th Avenue", 19.218));
        nbTrack.addStation(new Station("Monumento", 20.305));
        nbTrack.addStation(new Station("Balintawak", 22.555));
        nbTrack.addStation(new Station("Fernando Poe Jr.", 24.425));

        nbTrack.addStation(new Station("North Track Switch",nbTrack.getTotalLengthKm(),fpjDepot)
        );
    }
}
