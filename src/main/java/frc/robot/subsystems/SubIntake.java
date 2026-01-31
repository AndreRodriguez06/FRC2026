package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MechanismConstants;

public class SubIntake extends SubsystemBase {

  private SparkMax m_IntakeM;
  public static SubIntake instance;
  private SparkMaxConfig m_intakeConfig;

  public SubIntake() {

    m_IntakeM = new SparkMax(MechanismConstants.kIntakeID, MotorType.kBrushless);

    m_intakeConfig = new SparkMaxConfig();
    m_intakeConfig.smartCurrentLimit(40);
    m_IntakeM.configure(m_intakeConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public static SubIntake getInstance(){

    if(instance == null){
      instance = new SubIntake();
    }
    return instance;
  }

  public double getTurns(){

    return m_IntakeM.getEncoder().getPosition();
  }

  public void Feed(){
    m_IntakeM.set(0.7);
  }

  public void StopFeed(){
    m_IntakeM.set(0);

  }

  @Override
  public void periodic() {
  }
}
