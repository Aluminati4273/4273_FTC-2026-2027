package org.firstinspires.ftc.teamcode.Hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TurretTurn {
    public DcMotorEx t;
    int i = 0;

    public void init(HardwareMap hwMap) {
        t = hwMap.get(DcMotorEx.class, "Turret");
        t.setPower(.25);
        t.setTargetPosition(i);
        t.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void test(boolean leftD, boolean rightD){
        if(leftD){
            i++;
        }
        if(rightD){
            i--;
        }
        t.setTargetPosition(i);
    }
}
