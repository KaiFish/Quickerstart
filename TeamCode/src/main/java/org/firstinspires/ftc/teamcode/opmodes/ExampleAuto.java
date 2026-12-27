package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;

// Make sure you have added Ivy to your gradle dependencies
// Quickerstart already has this added.
// See https://pedropathing.com/docs/ivy for more info
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous
@Disabled
public class ExampleAuto extends OpMode {
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    // our poses
    private final Pose startPose = poseFactory.of(24, 24, 0);
    private final Pose scorePose = poseFactory.of(48, 48, 90);
    private final Pose parkPose = poseFactory.of(72, 48, 90);
    private final Pose controlPose = poseFactory.of(36, 60, 45);

    private Path startToScore() {
        //start to score
        return line(startPose, scorePose).linear(startPose, scorePose);
    }

    private Path park() {
        //Examples, start to park
        //return line(startPose, parkPose).linear(startPose, parkPose);
        // start to park with curve
        //  return curve(startPose, controlPose, parkPose).linear(startPose, parkPose);

        //score to park
        return line(scorePose, parkPose).linear(scorePose, parkPose);
    }

    @Override
    public void init() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }
    @Override
    public void start() {
        //Code to use one path
        //schedule(follow(follower, park()));

        //Code to follow multiple paths
        schedule(autoRoutine());

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.update();
    }
    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
    private Command autoRoutine() {
        return sequential(
                follow(follower, startToScore()),
                // Add mechanism commands here.
                follow(follower, park())
        );
    }

    // Stores final Auto pose to be used in TeleOp
    @Override
    public void stop() {
        OpModeStorage.autonomousEndPose = follower.pose(); //saves your position in that file
    }


}
