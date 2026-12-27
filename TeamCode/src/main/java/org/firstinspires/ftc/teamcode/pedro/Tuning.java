package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.OTOSLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.OTOSTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.Tests;

/*
 * Tuners will show up here: http://192.168.43.1:10158
 * Tuners must be completed in the correct order. Most tuners will produce output that should be
 * pasted into the Constants file.
 *
 * You must rebuild and resend the code to the robot before using each tuner/test.
 *
 * This is the setup for Mecanum and SparkFunOTOS. If using something else, update all applicable
 *  references.
 *
 * See other localization options here: https://pedropathing.com/docs/pathing/tuning/localization
 * 
 */

/*
 * Tuning Steps
 * 1. In your browser, complete the drivetrain tuning to determine motor directions. Paste
 * generated code into the Constants file
 * 2. In the tests function: uncomment the first return. In the browser, select Tests and then
 * Driving. You can drive the robot with the gamepad to check movement.
 * 3. Uncomment the otosTuner function. In the browser, use the localization tuner to configure
 * your odometry. Paste generated code into the Constants file.
 * 4. In the tests function: recomment the first return and uncomment the second. In the browser,
 * select Tests and then Localization. You should see the robot's position on the field changing
 * and starts at (0, 0). Observe the movements, make sure moving forward increases x and
 * strafing left increases y.
 * 5. Uncomment the foresightTuner function. In the browser, use the foresight tuner. You need
 * plenty of space to complete this tuner. Paste generated code into the Constants file.
 * 6. In the tests function: recomment the second return and uncomment the last. In the browser,
 * you now have access to many different tests.
 * See https://pedropathing.com/docs/pathing/tuning/test for more details.
 * 7. In the Constants file, remove the return null and uncomment the complete return.
 * YAY YOU DID IT
 */

/*
 * Finished tuning but still having issues?
 * Check the Pedro Pathing FAQ: https://pedropathing.com/docs/pathing/faq
 * or the Pedro Pathing discord (Link at FAQ)
 */
public class Tuning {

    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }

    /*
    @Tuner
    public static Procedure otosTuner() {
        return new OTOSTuner();
    }
     */

    /*
    @Tuner
    public static Procedure foresightTuner() {
        return new ForesightTuner((hardwareMap) -> new OTOSLocalizer(hardwareMap,
                Constants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, Constants.drivetrainConfig));
    }
     */

    @Tuner
    public static Procedure tests() {
        return null;
        /*
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig), null, null);
         */

        /*
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig),
                (hardwareMap -> new OTOSLocalizer(hardwareMap, Constants.localizerConfig)), null);
         */

        /*
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig),
                (hardwareMap -> new OTOSLocalizer(hardwareMap, Constants.localizerConfig)), () ->
                new Foresight(Constants.foresightConfig));
         */
    }

}
