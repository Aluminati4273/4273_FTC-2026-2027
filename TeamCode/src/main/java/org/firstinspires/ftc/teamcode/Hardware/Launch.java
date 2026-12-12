package org.firstinspires.ftc.teamcode.Hardware;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class Launch {
    public DcMotorEx launch;
    public int max = (1300/60)*28;
    public void init(HardwareMap hwMap) {
        launch = hwMap.get(DcMotorEx.class, "bob");
        launch.setMode(RUN_USING_ENCODER);

    }
    public double calculateRPM(){
        double ticksPerSecond = launch.getVelocity();
        double rpm = (ticksPerSecond / 28) * 60.0;
        return rpm;
    }

    public void launch(double rTrigger){
        launch.setPower(rTrigger/2.2);
    }

    public void setPower(double power){
        launch.setPower(power);
    }
}
