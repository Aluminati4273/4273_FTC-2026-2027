package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Autonomous
public class limelight_test extends OpMode {
    private Limelight3A blue;

    @Override
    public void init() {
        blue = hardwareMap.get(Limelight3A.class, "Limelight");
        blue.pipelineSwitch(9); // 9 blue, 8 red, 7 yellow
    }

    @Override
    public void start(){
        blue.start();

    }

    @Override
    public void loop() {
        LLResult BllResult = blue.getLatestResult();
        if(BllResult != null && BllResult.isValid()){
            telemetry.addData("Target X offset", BllResult.getTx());
            telemetry.addData("Target Y offset", BllResult.getTy());
            telemetry.addData("Target Area offset", BllResult.getTa());
        }

    }
}
