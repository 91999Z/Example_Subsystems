package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

/**
 * Large commented template for one swerve module.
 *
 * Uncomment only the imports, fields, and setup blocks that match the installed hardware.
 * Vendor libraries must be added to build.gradle before their APIs are uncommented.
 */
public class SwerveModuleSubsystem extends SubsystemBase {
  /* ============================== DRIVE MOTOR ============================== */
  // REV SparkMax / SparkFlex (add REVLib and uncomment the matching import):
  // import com.revrobotics.spark.SparkMax;
  // import com.revrobotics.spark.SparkLowLevel.MotorType;
  // private final SparkMax driveMotor =
  //     new SparkMax(Constants.SwerveConstants.DRIVE_MOTOR_CAN_ID, MotorType.kBrushless);

  // CTRE TalonFX (add Phoenix 6 and uncomment the matching import):
  // import com.ctre.phoenix6.hardware.TalonFX;
  // private final TalonFX driveMotor =
  //     new TalonFX(Constants.SwerveConstants.DRIVE_MOTOR_CAN_ID);

  // CTRE TalonSRX / VictorSPX (use only for older implementations):
  // import com.ctre.phoenix.motorcontrol.can.TalonSRX;
  // private final TalonSRX driveMotor =
  //     new TalonSRX(Constants.SwerveConstants.DRIVE_MOTOR_CAN_ID);

  // WPILib PWM / CAN motor alternatives:
  // private final PWMSparkMax driveMotor =
  //     new PWMSparkMax(Constants.SwerveConstants.DRIVE_PWM_CHANNEL);
  // private final WPI_VictorSPX driveMotor =
  //     new WPI_VictorSPX(Constants.SwerveConstants.DRIVE_MOTOR_CAN_ID);

  /* ============================== TURN MOTOR =============================== */
  // REV brushless turning motor:
  // import com.revrobotics.spark.SparkMax;
  // import com.revrobotics.spark.SparkLowLevel.MotorType;
  // private final SparkMax turnMotor =
  //     new SparkMax(Constants.SwerveConstants.TURN_MOTOR_CAN_ID, MotorType.kBrushless);

  // CTRE Falcon 500 / Kraken turning motor:
  // import com.ctre.phoenix6.hardware.TalonFX;
  // private final TalonFX turnMotor =
  //     new TalonTalFX(Constants.SwerveConstants.TURN_MOTOR_CAN_ID);

  /* ============================== ABSOLUTE ENCODERS ======================== */
  // CTRE CANcoder:
  // import com.ctre.phoenix6.hardware.CANcoder;
  // private final CANcoder absoluteEncoder =
  //     new CANcoder(Constants.SwerveConstants.TURN_ENCODER_CAN_ID);

  // WPILib DutyCycleEncoder:
  // import edu.wpi.first.wpilibj.DutyCycleEncoder;
  // private final DutyCycleEncoder absoluteEncoder =
  //     new DutyCycleEncoder(Constants.SwerveConstants.DUTY_CYCLE_ENCODER_DIO);

  // Analog absolute encoder/potentiometer:
  // import edu.wpi.first.wpilibj.AnalogEncoder;
  // private final AnalogEncoder absoluteEncoder =
  //     new AnalogEncoder(Constants.SwerveConstants.ANALOG_ENCODER_CHANNEL);

  /* ============================== RELATIVE ENCODERS ======================== */
  // WPILib relative encoder:
  // import edu.wpi.first.wpilibj.Encoder;
  // private final Encoder encoder =
  //     new Encoder(Constants.SwerveConstants.ENCODER_A_DIO,
  //         Constants.SwerveConstants.ENCODER_B_DIO);

  // REV built-in encoders are normally obtained from the motor controller:
  // private final RelativeEncoder driveEncoder = driveMotor.getEncoder();
  // private final RelativeEncoder turnEncoder = turnMotor.getEncoder();

  /* ============================== MOTOR CONFIGURATION ====================== */
  // import com.revrobotics.spark.config.SparkMaxConfig;
  // import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
  // private SparkMaxConfig configureDriveMotor() {
  //   SparkMaxConfig config = new SparkMaxConfig();
  //   config.idleMode(IdleMode.kBrake);
  //   config.smartCurrentLimit(Constants.SwerveConstants.DRIVE_CURRENT_LIMIT_AMPS);
  //   config.inverted(Constants.SwerveConstants.DRIVE_INVERTED);
  //   config.encoder.positionConversionFactor(Constants.SwerveConstants.DRIVE_POSITION_FACTOR);
  //   config.encoder.velocityConversionFactor(Constants.SwerveConstants.DRIVE_VELOCITY_FACTOR);
  //   return config;
  // }

  // CTRE software configuration examples:
  // import com.ctre.phoenix6.configs.TalonFXConfiguration;
  // private TalonFXConfiguration configureDriveMotor() {
  //   TalonFXConfiguration config = new TalonFXConfiguration();
  //   config.MotorOutput.Inverted =
  //       Constants.SwerveConstants.DRIVE_INVERTED
  //           ? InvertedValue.CounterClockwise_Positive
  //           : InvertedValue.Clockwise_Positive;
  //   config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
  //   config.CurrentLimits.StatorCurrentLimitEnable = true;
  //   config.CurrentLimits.StatorCurrentLimit =
  //       Constants.SwerveConstants.DRIVE_CURRENT_LIMIT_AMPS;
  //   return config;
  // }

  /* ============================== CLOSED LOOP ============================= */
  // WPILib PID controller:
  // import edu.wpi.first.math.controller.PIDController;
  // import edu.wpi.first.math.controller.SimpleMotorFeedforward;
  // private final PIDController turnPID =
  //     new PIDController(Constants.SwerveConstants.TURN_KP,
  //         Constants.SwerveConstants.TURN_KI,
  //         Constants.SwerveConstants.TURN_KD);
  // private final SimpleMotorFeedforward driveFeedforward =
  //     new SimpleMotorFeedforward(Constants.SwerveConstants.DRIVE_KS,
  //         Constants.SwerveConstants.DRIVE_KV,
  //         Constants.SwerveConstants.DRIVE_KA);

  // REV closed-loop controller options:
  // private final SparkClosedLoopController driveClosedLoop = driveMotor.getClosedLoopController();
  // private final SparkClosedLoopController turnClosedLoop = turnMotor.getClosedLoopController();

  // CTRE closed-loop options:
  // import com.ctre.phoenix6.controls.VelocityVoltage;
  // import com.ctre.phoenix6.controls.PositionVoltage;
  // private final VelocityVoltage driveVelocityRequest = new VelocityVoltage(0);
  // private final PositionVoltage turnPositionRequest = new PositionVoltage(0);

  /* ============================== SAFETY ================================ */
  // Digital limit switch or hall-effect limit:
  // import edu.wpi.first.wpilibj.DigitalInput;
  // private final DigitalInput turnLimitSwitch =
  //     new DigitalInput(Constants.SwerveConstants.TURN_LIMIT_DIO);

  /* ============================== CONSTRUCTOR ============================ */
  public SwerveModuleSubsystem() {
    // TODO: Apply motor configuration only after the CAN IDs, inversions, offsets, and units are set.

    // turnPID.enableContinuousInput(-Math.PI, Math.PI);

    // Absolute encoder reset:
    // resetToAbsolute();
  }

  /* ============================== MODULE STATE =========================== */
  // WPILib module types:
  // import edu.wpi.first.math.kinematics.SwerveModuleState;
  // import edu.wpi.first.math.kinematics.SwerveModulePosition;
  // import edu.wpi.first.math.geometry.Rotation2d;

  /** Placeholder for applying an optimized swerve module state. */
  public void setDesiredState(Object desiredState) {
    // TODO: Replace Object with SwerveModuleState.
    // SwerveModuleState state = (SwerveModuleState) desiredState;
    // state.optimize(getTurnAngle());
    // state.cosineScale(getTurnAngle());

    // Drive using voltage:
    // double driveVolts = driveFeedforward.calculate(state.speedMetersPerSecond);
    // driveMotor.setVoltage(driveVolts);

    // Closed-loop drive using the module encoder:
    // driveClosedLoop.setReference(state.speedMetersPerSecond,
    //     SparkBase.ControlType.kVelocity);

    // Turning using PID:
    // double turnOutput = turnPID.calculate(getTurnAngle().getRadians(),
    //     state.angle.getRadians());
    // turnMotor.set(turnOutput);
  }

  /** Direct-speed and angle convenience block. */
  public void setDesiredState(double driveMetersPerSecond, double turnAngleRadians) {
    // TODO: Construct a SwerveModuleState and call setDesiredState(...).
    // SwerveModuleState state = new SwerveModuleState(driveMetersPerSecond,
    //     new Rotation2d(turnAngleRadians));
    // setDesiredState(state);
  }

  /** Placeholder current module state. */
  public Object getCurrentState() {
    // TODO: Replace Object with SwerveModuleState.
    // return new SwerveModuleState(getDriveVelocityMetersPerSecond(), getTurnAngle());
    return null;
  }

  /** Placeholder current module position. */
  public Object getPosition() {
    // TODO: Replace Object with SwerveModulePosition.
    // return new SwerveModulePosition(getDriveDistanceMeters(), getTurnAngle());
    return null;
  }

  /* ============================== MEASUREMENTS =========================== */
  public double getDriveDistanceMeters() {
    // TODO: Read and convert the selected drive encoder to meters.
    // return driveMotor.getEncoder().getPosition();
    return 0.0;
  }

  public double getDriveVelocityMetersPerSecond() {
    // TODO: Read and convert the selected drive encoder to meters per second.
    // return driveMotor.getEncoder().getVelocity();
    return 0.0;
  }

  public Object getTurnAngle() {
    // TODO: Replace Object with Rotation2d and read the selected absolute encoder.
    // DutyCycleEncoder example:
    // return Rotation2d.fromRotations(absoluteEncoder.get() - Constants.SwerveConstants.OFFSET);
    // CANcoder example:
    // return Rotation2d.fromRotations(absoluteEncoder.getAbsolutePosition().getValueAsDouble()
    //     - Constants.SwerveConstants.OFFSET);
    return null;
  }

  /* ============================== CALIBRATION =========================== */
  /** Resets the relative turning encoder using the absolute encoder offset. */
  public void resetToAbsolute() {
    // DutyCycleEncoder example:
    // double absoluteAngle = absoluteEncoder.get() * 2.0 * Math.PI
    //     - Constants.SwerveConstants.OFFSET_RADIANS;
    // turnMotor.getEncoder().setPosition(absoluteAngle
    //     / Constants.SwerveConstants.TURN_POSITION_FACTOR);

    // CANcoder example:
    // double absoluteRotations = absoluteEncoder.getAbsolutePosition().getValueAsDouble()
    //     - Constants.SwerveConstants.ABSOLUTE_ENCODER_OFFSET_ROTATIONS;
    // turnMotor.getEncoder().setPosition(absoluteRotations
    //     * Constants.SwerveConstants.TURN_POSITION_FACTOR);
  }

  /* ============================== TELEMETRY ============================== */
  public void publishTelemetry() {
    // import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
    // SmartDashboard.putNumber("Module/Drive Meters", getDriveDistanceMeters());
    // SmartDashboard.putNumber("Module/Drive MPS", getDriveVelocityMetersPerSecond());
    // SmartDashboard.putNumber("Module/Turn Degrees", getTurnAngleDegrees());
  }

  public double getTurnAngleDegrees() {
    // TODO: Convert getTurnAngle() from Rotation2d to degrees.
    return 0.0;
  }

  /* ============================== PERIODIC / STOP ========================= */
  @Override
  public void periodic() {
    // publishTelemetry();
  }

  /** Stops the drive and turn motors. */
  public void stop() {
    // turnMotor.set(0.0);
    // driveMotor.set(0.0);

    // CTRE voltage example:
    // driveMotor.setControl(new VoltageOut(0));
    // turnMotor.setControl(new VoltageOut(0));
  }
}
