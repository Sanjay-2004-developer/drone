package com.cooingdv.rcufo.tools;

import android.os.Handler;
import android.widget.ImageView;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.interfaces.FlyControllerDelegate;
import com.cooingdv.rcufo.socket.SocketClient;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class FlyController {
    private FlyControllerDelegate mDelegate;
    private Timer mFlyControlTimer;
    private WeakReference<Handler> mHandlerRef;
    private String TAG = getClass().getSimpleName();
    private final int SEND_COMMAND_INTERVAL = 50;
    private final int RESET_COMMAND_INTERVAL = 1000;
    public final int CONTROL_VALUES_MAX = 255;
    public final int CONTROL_VALUES_DEFAULT = 128;
    public final int CONTROL_VALUES_MIN = 1;
    private final int COMMAND_LENGTH = 8;
    private final int CONTROL_VALUES_BYTE0 = 102;
    private final int CONTROL_VALUES_BYTE7 = 153;
    private int controlByte1 = 128;
    private int controlByte2 = 128;
    private int controlAccelerator = 128;
    private int controlTurn = 128;
    private boolean isControlMode = false;
    private boolean isFixedHeightMode = false;
    private boolean isGravitySensor = false;
    private boolean isGestureMode = false;
    private boolean isTrackMode = false;
    private boolean isFastFly = false;
    private boolean isFastDrop = false;
    private boolean isEmergencyStop = false;
    private boolean isCircleTurn = false;
    private boolean isCircleTurnEnd = false;
    private boolean isNoHeadMode = false;
    private boolean isGyroCorrection = false;
    private boolean isUnLock = false;
    private boolean isFastReturn = false;
    private boolean isMusicMode = false;
    private boolean isFilterMode = false;

    public FlyController(Handler handler) {
        this.mHandlerRef = new WeakReference<>(handler);
    }

    public void setController(boolean z) {
        this.isControlMode = z;
        if (z) {
            if (this.mFlyControlTimer == null) {
                Timer timer = new Timer();
                this.mFlyControlTimer = timer;
                timer.schedule(new FlyControlTask(), 50L, 50L);
                return;
            }
            return;
        }
        Timer timer2 = this.mFlyControlTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.mFlyControlTimer = null;
            SocketClient.getInstance().debugSend(new byte[]{8, 1});
        }
    }

    private class FlyControlTask extends TimerTask {
        private FlyControlTask() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        
            if (r18.this$0.isUnLock != false) goto L18;
         */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
        @Override // java.util.TimerTask, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 610
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.tools.FlyController.FlyControlTask.run():void");
        }
    }

    public void setDelegate(FlyControllerDelegate flyControllerDelegate) {
        this.mDelegate = flyControllerDelegate;
    }

    public boolean isControlMode() {
        return this.isControlMode;
    }

    public int getControlByte1() {
        return this.controlByte1;
    }

    public boolean isFixedHeightMode() {
        return this.isFixedHeightMode;
    }

    public void setFixedHeightMode(boolean z) {
        this.isFixedHeightMode = z;
    }

    public boolean isGravitySensor() {
        return this.isGravitySensor;
    }

    public void setGravitySensor(boolean z) {
        this.isGravitySensor = z;
    }

    public boolean isGestureMode() {
        return this.isGestureMode;
    }

    public void setGestureMode(boolean z) {
        this.isGestureMode = z;
    }

    public boolean isTrackMode() {
        return this.isTrackMode;
    }

    public void setTrackMode(boolean z) {
        this.isTrackMode = z;
    }

    public void setControlByte1(int i2) {
        this.controlByte1 = i2;
    }

    public int getControlByte2() {
        return this.controlByte2;
    }

    public void setControlByte2(int i2) {
        this.controlByte2 = i2;
    }

    public int getControlAccelerator() {
        return this.controlAccelerator;
    }

    public void setControlAccelerator(int i2) {
        this.controlAccelerator = i2;
    }

    public int getControlTurn() {
        return this.controlTurn;
    }

    public void setControlTurn(int i2) {
        this.controlTurn = i2;
    }

    public boolean isFastFly() {
        return this.isFastFly;
    }

    public void setFastFly(final ImageView imageView) {
        if (this.isFastFly) {
            return;
        }
        this.isFastFly = true;
        imageView.setImageResource(C3197R.mipmap.icon_up_yellow);
        WeakReference<Handler> weakReference = this.mHandlerRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.mHandlerRef.get().postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.tools.FlyController.1
            @Override // java.lang.Runnable
            public void run() {
                FlyController.this.isFastFly = false;
                imageView.setImageResource(C3197R.drawable.drawable_up);
            }
        }, 1000L);
    }

    public boolean isFastDrop() {
        return this.isFastDrop;
    }

    public void setFastDrop(final ImageView imageView) {
        if (this.isFastDrop) {
            return;
        }
        this.isFastDrop = true;
        imageView.setImageResource(C3197R.mipmap.icon_down_yellow);
        WeakReference<Handler> weakReference = this.mHandlerRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.mHandlerRef.get().postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.tools.FlyController.2
            @Override // java.lang.Runnable
            public void run() {
                FlyController.this.isFastDrop = false;
                imageView.setImageResource(C3197R.drawable.drawable_down);
            }
        }, 1000L);
    }

    public boolean isEmergencyStop() {
        return this.isEmergencyStop;
    }

    public void setEmergencyStop(final ImageView imageView) {
        if (this.isEmergencyStop) {
            return;
        }
        this.isEmergencyStop = true;
        imageView.setImageResource(C3197R.mipmap.icon_stop_yellow);
        WeakReference<Handler> weakReference = this.mHandlerRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.mHandlerRef.get().postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.tools.FlyController.3
            @Override // java.lang.Runnable
            public void run() {
                FlyController.this.isEmergencyStop = false;
                imageView.setImageResource(C3197R.drawable.drawable_stop);
            }
        }, 1000L);
    }

    public boolean isCircleTurn() {
        return this.isCircleTurn;
    }

    public void setCircleTurn(ImageView imageView) {
        boolean z = !this.isCircleTurn;
        this.isCircleTurn = z;
        if (z) {
            imageView.setImageResource(C3197R.drawable.drawable_top_fip_yellow);
        } else {
            imageView.setImageResource(C3197R.drawable.drawable_top_fip);
        }
    }

    public boolean isCircleTurnEnd() {
        return this.isCircleTurnEnd;
    }

    public void setCircleTurnEnd() {
        if (this.isCircleTurnEnd) {
            return;
        }
        this.isCircleTurn = false;
        this.isCircleTurnEnd = true;
        WeakReference<Handler> weakReference = this.mHandlerRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.mHandlerRef.get().postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.tools.FlyController.4
            @Override // java.lang.Runnable
            public void run() {
                FlyController.this.isCircleTurnEnd = false;
                FlyController.this.controlByte1 = 128;
                FlyController.this.controlByte2 = 128;
            }
        }, 600L);
    }

    public boolean isNoHeadMode() {
        return this.isNoHeadMode;
    }

    public void setNoHeadMode(ImageView imageView) {
        boolean z = !this.isNoHeadMode;
        this.isNoHeadMode = z;
        if (z) {
            imageView.setImageResource(C3197R.drawable.drawable_head_mode_yellow);
        } else {
            imageView.setImageResource(C3197R.drawable.drawable_head_mode_icon);
        }
    }

    public boolean isGyroCorrection() {
        return this.isGyroCorrection;
    }

    public void setGyroCorrection(final ImageView imageView) {
        if (this.isGyroCorrection) {
            return;
        }
        this.isGyroCorrection = true;
        imageView.setImageResource(C3197R.mipmap.icon_gyro_ywllow);
        WeakReference<Handler> weakReference = this.mHandlerRef;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.mHandlerRef.get().postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.tools.FlyController.5
            @Override // java.lang.Runnable
            public void run() {
                FlyController.this.isGyroCorrection = false;
                imageView.setImageResource(C3197R.drawable.drawable_gyr_icon);
            }
        }, 2000L);
    }

    public boolean isMusicMode() {
        return this.isMusicMode;
    }

    public void setMusicMode(boolean z) {
        this.isMusicMode = z;
    }

    public boolean isFilterMode() {
        return this.isFilterMode;
    }

    public void setFilterMode(boolean z) {
        this.isFilterMode = z;
    }
}
