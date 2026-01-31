package frc.robot;

import edu.wpi.first.math.geometry.Translation2d;

public final class Constants {

  public static class SwerveConstants {

    public static final int kFLDriveID = 2;
    public static final int kFRDriveID = 3;
    public static final int kBLDriveID = 6;
    public static final int kBRDriveID = 8;

    public static final int kFLTurnID = 1;
    public static final int kFRTurnID = 4;
    public static final int kBLTurnID = 5;
    public static final int kBRTurnID = 7;

    public static final int kFLEncoderID = 21;
    public static final int kFREncoderID = 24;
    public static final int kBLEncoderID = 23;
    public static final int kBREncoderID = 22;

    public static final boolean kFLDriveInverted = true;
    public static final boolean kFRDriveInverted = true;
    public static final boolean kBLDriveInverted = true;
    public static final boolean kBRDriveInverted = false;

    public static final boolean kFLTurnInverted = false;
    public static final boolean kFRTurnInverted = false;
    public static final boolean kBLTurnInverted = false;
    public static final boolean kBRTurnInverted = false;

    public static final boolean kFLEncoderInverted = false;
    public static final boolean kFREncoderInverted = false;
    public static final boolean kBLEncoderInverted = false;
    public static final boolean kBREncoderInverted = false;

    public static final int kGyroID = 25;

    public static final double kP_PID_Drive = 0.25;
    public static final double kI_PID_Drive = 0.12;
    public static final double kD_PID_Drive = 0.01;

    public static final double kP_PID_Turn = 0.003;

    public static final int kLimitCurrentDrive = 45;
    public static final int kLimitCurrentTurn = 35;
  } 

  public static class RobotConstants {

    public static final double kWheelRadio = 0.05;
    public static final double kWheelLenght = 2 * Math.PI * kWheelRadio;
    public static final double kWheelTransmision = 6.75;
    public static final double kDistanceFront_Back = 0.66;
    public static final double kDistanceLeft_Right = 0.66;

    private static final double kMaxSpeedMPerSec = 4.5;
    private static final double kPowerPercent = 65;
    public static final double kPower = kMaxSpeedMPerSec * (kPowerPercent / 100);
    public static final Translation2d kFL_Location = new Translation2d(kDistanceFront_Back / 2,
         kDistanceLeft_Right / 2);
    public static final Translation2d kFR_Location = new Translation2d(kDistanceFront_Back / 2,
        -kDistanceLeft_Right / 2);
    public static final Translation2d kBL_Location = new Translation2d(-kDistanceFront_Back / 2,
         kDistanceLeft_Right / 2);
    public static final Translation2d kBR_Location = new Translation2d(-kDistanceFront_Back / 2,
        -kDistanceLeft_Right / 2);

    public static final int kLedPort = 0;
    public static final boolean redAlliance = true;
  }

  public static class MechanismConstants{

    public static final int kBeltID = 15;
    public static final int kBedgeLeftID = 13;
    public static final int kBedgeRightID = 12;
    public static final int kIntakeID = 14;
    public static final int kShootmotor1 = 9; 
    public static final int kShootmotor2 = 10;
    public static final int kShootmotor3 = 11;

    public static final double kP = 0.0006; //0.00025 //0.003  //0.001  //0.0009
    public static final double kI = 0.000;//0.005    //0.008 //0.0003  //0.0002
    public static final double kD = 0.00005;          //0.001 //0.0001      //0.0

    public static final double kPAngular = 0.000088;
    public static final double kIAngular = 0.0;
    public static final double kDAngular = 0.0;

  }
  
  public static class FieldConstants{

    public static final double aprilTagHubHeightM = 1.12395 - 0.53;
  }
}
