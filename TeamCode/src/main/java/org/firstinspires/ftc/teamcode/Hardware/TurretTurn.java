package org.firstinspires.ftc.teamcode.Hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TurretTurn {
    public DcMotorEx t;

    public void init(HardwareMap hwMap) {
        t = hwMap.get(DcMotorEx.class, "Turret");
        t.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public void test(boolean a, boolean b, boolean y, boolean x){
        if(a){
            t.setTargetPosition(185);
        }
        else if(b){
            t.setTargetPosition(370);
        }
        else if(y){
            t.setTargetPosition(555);
        }
        else if(x) {
            t.setTargetPosition(739);
        }
    }
}
