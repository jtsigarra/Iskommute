package lrt;

import java.util.List;

public final class LRTTrackPoints {

    private LRTTrackPoints() {}

    public static List<double[]> southbound() {
        return List.of(
            new double[]{0.273, -0.03},   // Depot
            new double[]{0, 0},           // FPJ
            new double[]{-1.87, 0},       // Balintawak
            new double[]{-3.83, 0},       // Monumento Bend
            new double[]{-3.83, -0.29},   // Monumento
            new double[]{-3.83, -1.377},  // 5th Avenue
            new double[]{-3.83, -2.331},  // R. Papa
            new double[]{-3.83, -2.991},  // Abad Santos
            new double[]{-3.83, -3.918},  // Blumentritt
            new double[]{-3.83, -4.589},  // Tayuman
            new double[]{-3.83, -5.207},  // Bambang
            new double[]{-3.83, -5.855},  // Doroteo Jose
            new double[]{-3.83, -6.54},   // Carriedo
            new double[]{-3.83, -7.265},  // Central Terminal
            new double[]{-3.83, -8.027},  // UN Bend
            new double[]{-3.625, -8.43},  // United Nations
            new double[]{-3.283, -9.102}, // Pedro Gil
            new double[]{-2.935, -9.815}, // Quirino Ave
            new double[]{-2.560, -10.552},// Vito Cruz
            new double[]{-2.303, -11.581},// Gil Puyat
            new double[]{-2.139, -12.292},// Libertad
            new double[]{-1.912, -13.276},// EDSA
            new double[]{-2.224, -13.775},// Baclaran
            new double[]{-2.224, -14.644},// Redemptorist-Aseana
            new double[]{-2.224, -15.947},// MIA Road
            new double[]{-2.224, -17.088},// PITX
            new double[]{-2.224, -18.481},// Ninoy Aquino Avenue
            new double[]{-2.224, -20.127},// Dr. Santos
            new double[]{-2.194, -20.4}
        );
    }

    public static List<double[]> northbound() {
        return List.of(
            new double[]{-2.194, -20.4},
            new double[]{-2.164, -20.127}, // Dr. Santos
            new double[]{-2.164, -18.541}, // Ninoy Aquino Avenue
            new double[]{-2.164, -17.148}, // PITX
            new double[]{-2.164, -16.007}, // MIA Road
            new double[]{-2.164, -14.704}, // Redemptorist-Aseana
            new double[]{-2.164, -13.775}, // Baclaran
            new double[]{-1.852, -13.276}, // EDSA
            new double[]{-2.064, -12.352}, // Libertad
            new double[]{-2.235, -11.641}, // Gil Puyat
            new double[]{-2.500, -10.552}, // Vito Cruz
            new double[]{-2.875, -9.815},  // Quirino Ave
            new double[]{-3.223, -9.102},  // Pedro Gil
            new double[]{-3.565, -8.43},   // United Nations
            new double[]{-3.770, -8.027},  // UN Bend
            new double[]{-3.770, -7.325},  // Central Terminal
            new double[]{-3.770, -6.600},  // Carriedo
            new double[]{-3.770, -5.915},  // Doroteo Jose
            new double[]{-3.770, -5.267},  // Bambang
            new double[]{-3.770, -4.649},  // Tayuman
            new double[]{-3.770, -3.978},  // Blumentritt
            new double[]{-3.770, -3.051},  // Abad Santos
            new double[]{-3.770, -2.391},  // R. Papa
            new double[]{-3.770, -1.437},  // 5th Avenue
            new double[]{-3.770, -0.350},  // Monumento
            new double[]{-3.770, -0.060},  // Monumento Bend
            new double[]{-1.810, -0.060},  // Balintawak
            new double[]{0.0, -0.060},     // FPJ
            new double[]{0.273, -0.030}    // Depot
        );
    }
}
