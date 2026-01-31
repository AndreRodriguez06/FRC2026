package frc.robot.math;

import frc.robot.Constants.RobotConstants;

public class Conversions {

    //---------------------------LIMELIGHT-----------------------------------

    private static double[] Meters = {
       1.68,
       2.0,
       2.35,
       3.0
    };
    private static double[] RPM = {
       2360,
       2450,
       2540,
       2750
    };
    private static int lenght = Meters.length -1;
    private static double outputRPM;

    public static double distanceToRPM(double actualM){

        if(actualM > Meters[0] && actualM < Meters[lenght]){

            for(int i = lenght; i >= 0; i--){

                if (actualM > Meters[i]) {
                    // double difM = Meters[i+1] - Meters[i];
                    // double difR = RPM[i+1] - RPM[i];

                    // double difm = actualM - Meters[1];

                    // double percent = difm/difM;

                    // outputRPM = RPM[i] + (difR*percent);
                    outputRPM = RPM[i] + (RPM[i+1] - RPM[i])*((actualM - Meters[1]) / (Meters[i+1] - Meters[i]));
                }
            }
        }
        else{
            outputRPM = 0;
        }
        return outputRPM;
    }

    //---------------------------SWERVE-----------------------------------

    public static double encToDegrees(double value, boolean inverted){

        value *= 360;
        value *= inverted ? -1 : 1;
        return value;
    }

    public static double rpmToMPerSec(double RPM){

        double wheelRPM = RPM / RobotConstants.kWheelTransmision;
        double wheelRadPerSec = wheelRPM * (2 * Math.PI / 60);
        return wheelRadPerSec * RobotConstants.kWheelRadio;
    }

    public static double driveTurnsToM(double turns){

        double turnsWheel = turns / RobotConstants.kWheelTransmision;
        double meters = turnsWheel * RobotConstants.kWheelLenght;
        return meters;
    }

    public static double gyroReverse(double heading){

        double headingRev = heading += (heading < 0) ? 180 : -180;
        return headingRev; 
    }
}
