package com.cooingdv.rcufo.socket;

import android.app.Activity;
import com.cooingdv.rcufo.base.MainApplication;
import com.cooingdv.rcufo.dialog.EnterPasswordDialog;
import com.cooingdv.rcufo.dialog.PasswordDialog;
import com.cooingdv.rcufo.interfaces.OnSocketListener;
import com.cooingdv.rcufo.socket.UdpComm;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.ReentrantLock;
import tv.danmaku.ijk.media.widget.IjkMpOptions;
import tv.danmaku.ijk.media.widget.IjkVideoView;

/* loaded from: classes2.dex */
public class SocketClient {

    /* renamed from: GL */
    public static final int f13308GL = 2;
    private static final int RECONNECT_INTERVAL = 500;
    private static String TAG = "SocketClient";

    /* renamed from: TC */
    public static final int f13309TC = 10;
    private static final int VIDEO_VIEW_ASPECT = 3;
    private static final int VIDEO_VIEW_RENDER = 2;
    private static SocketClient mSocketClient;
    private Activity activity;
    private EnterPasswordDialog enterPasswordDialog;
    private boolean isChangePassword;
    private boolean isPasswordCorrect;
    private boolean isRestart;
    private OnSocketListener mOnSocketListener;
    private IjkVideoView mVideoView;
    private Timer netSendTimer;
    private PasswordDialog passwordDialog;
    private UdpComm udpComm;
    private String mVideoPath = Config.PREVIEW_ADDRESS;
    private final ReentrantLock sendLock = new ReentrantLock();
    private String wifiPassword = "";
    private int mDeviceType = 0;
    private int switchCameraReset = 0;
    private boolean isSwitchCamera = false;
    private boolean isSwitchingCamera = false;
    private final IjkVideoView.IVideoView.OnPreparedListener mPlayerPreparedListener = new IjkVideoView.IVideoView.OnPreparedListener() { // from class: com.cooingdv.rcufo.socket.SocketClient.1
        @Override // tv.danmaku.ijk.media.widget.IjkVideoView.IVideoView.OnPreparedListener
        public void onPrepared(IjkVideoView ijkVideoView) {
            SocketClient.this.mVideoView.setOutputOriginalVideo(true);
            if (SocketClient.this.isSwitchingCamera) {
                SocketClient.this.isSwitchingCamera = false;
            } else {
                SocketClient.this.startUdpTask();
            }
            if (SocketClient.this.mOnSocketListener != null) {
                SocketClient.this.mOnSocketListener.onConnected();
            }
            MainApplication.getInstance().setFakeResolutionNumber(0);
            if (!SocketClient.this.isRestart) {
                SocketClient.this.isChangePassword = false;
                SocketClient.this.isPasswordCorrect = false;
                SocketClient.this.wifiPassword = "";
            }
            SocketClient.this.isRestart = false;
        }
    };
    private final IjkVideoView.IVideoView.OnErrorListener mPlayerErrorListener = new IjkVideoView.IVideoView.OnErrorListener() { // from class: com.cooingdv.rcufo.socket.SocketClient$$ExternalSyntheticLambda4
        @Override // tv.danmaku.ijk.media.widget.IjkVideoView.IVideoView.OnErrorListener
        public final boolean onError(IjkVideoView ijkVideoView, int i2, int i3) {
            return SocketClient.this.m31847lambda$new$0$comcooingdvrcufosocketSocketClient(ijkVideoView, i2, i3);
        }
    };
    private final IjkVideoView.IVideoView.OnReceivedOriginalDataListener mReceivedOriginalDataListener = new IjkVideoView.IVideoView.OnReceivedOriginalDataListener() { // from class: com.cooingdv.rcufo.socket.SocketClient.2
        @Override // tv.danmaku.ijk.media.widget.IjkVideoView.IVideoView.OnReceivedOriginalDataListener
        public void onReceivedOriginalData(IjkVideoView ijkVideoView, byte[] bArr, int i2, int i3, int i4, int i5) {
            if (SocketClient.this.mOnSocketListener != null) {
                SocketClient.this.mOnSocketListener.onVideo(bArr);
            }
        }
    };
    private final IjkVideoView.IVideoView.OnCompletionListener mPlayerCompletionListener = new IjkVideoView.IVideoView.OnCompletionListener() { // from class: com.cooingdv.rcufo.socket.SocketClient.3
        @Override // tv.danmaku.ijk.media.widget.IjkVideoView.IVideoView.OnCompletionListener
        public void onCompletion(IjkVideoView ijkVideoView) {
            SocketClient.this.mVideoView.stopPlayback();
            SocketClient.this.mVideoView.release(true);
            SocketClient.this.mVideoView.stopBackgroundPlay();
            SocketClient.this.cancelUdpTask();
        }
    };

    public static SocketClient getInstance() {
        if (mSocketClient == null) {
            synchronized (SocketClient.class) {
                if (mSocketClient == null) {
                    mSocketClient = new SocketClient();
                }
            }
        }
        return mSocketClient;
    }

    public void setOnSocketListener(OnSocketListener onSocketListener) {
        this.mOnSocketListener = onSocketListener;
    }

    public boolean isChangePassword() {
        return this.isChangePassword;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public boolean isPasswordCorrect() {
        return this.isPasswordCorrect;
    }

    public void setPasswordCorrect(boolean z) {
        this.isPasswordCorrect = z;
    }

    public String getWifiPassword() {
        return this.wifiPassword;
    }

    public boolean initVideoView(IjkVideoView ijkVideoView) {
        if (ijkVideoView == null) {
            return false;
        }
        this.mVideoView = ijkVideoView;
        ijkVideoView.setRender(2);
        this.mVideoView.setAspectRatio(3);
        this.mVideoView.setOnPreparedListener(this.mPlayerPreparedListener);
        this.mVideoView.setOnErrorListener(this.mPlayerErrorListener);
        this.mVideoView.setOnReceivedOriginalDataListener(this.mReceivedOriginalDataListener);
        this.mVideoView.setOnCompletionListener(this.mPlayerCompletionListener);
        applyOptionsToVideoView(this.mVideoView);
        this.mVideoView.setVideoPath(Config.PREVIEW_ADDRESS);
        return true;
    }

    private void applyOptionsToVideoView(IjkVideoView ijkVideoView) {
        IjkMpOptions defaultOptions = IjkMpOptions.defaultOptions();
        defaultOptions.setPlayerOption("mediacodec", 0L);
        defaultOptions.setPlayerOption("readtimeout", 5000000L);
        defaultOptions.setPlayerOption("preferred-image-type", 0L);
        defaultOptions.setPlayerOption("image-quality-min", 2L);
        defaultOptions.setPlayerOption("image-quality-max", 20L);
        defaultOptions.setPlayerOption("preferred-video-type", 2L);
        defaultOptions.setPlayerOption("video-need-transcoding", 1L);
        defaultOptions.setPlayerOption("mjpeg-pix-fmt", 1L);
        defaultOptions.setPlayerOption("video-quality-min", 2L);
        defaultOptions.setPlayerOption("video-quality-max", 20L);
        defaultOptions.setPlayerOption("x264-option-preset", 0L);
        defaultOptions.setPlayerOption("x264-option-tune", 5L);
        defaultOptions.setPlayerOption("x264-option-profile", 1L);
        defaultOptions.setPlayerOption("x264-params", "crf=23");
        defaultOptions.setPlayerOption("auto-drop-record-frame", 3L);
        defaultOptions.setCodecOption("err_detect", "explode");
        ijkVideoView.setOptions(defaultOptions);
    }

    /* renamed from: lambda$new$0$com-cooingdv-rcufo-socket-SocketClient, reason: not valid java name */
    /* synthetic */ boolean m31847lambda$new$0$comcooingdvrcufosocketSocketClient(IjkVideoView ijkVideoView, int i2, int i3) {
        stopAndRestartPlayback();
        cancelUdpTask();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startUdpTask() {
        UdpComm udpComm = UdpComm.getInstance("192.168.1.1", 7099);
        this.udpComm = udpComm;
        udpComm.setCallback(new UdpComm.UdpCommCallback() { // from class: com.cooingdv.rcufo.socket.SocketClient$$ExternalSyntheticLambda1
            @Override // com.cooingdv.rcufo.socket.UdpComm.UdpCommCallback
            public final void onReceiveData(byte[] bArr) {
                SocketClient.this.m31848lambda$startUdpTask$1$comcooingdvrcufosocketSocketClient(bArr);
            }
        });
        this.udpComm.initSendRecvThread();
        Timer timer = new Timer();
        this.netSendTimer = timer;
        timer.schedule(new HeartBeatTask(), 0L, 1000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r13[9] == 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        if (r2 == 80) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
    
        if (r2 == 81) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
    
        if (r2 == 82) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r2 != 85) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        if (r3 != 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
    
        if (r0 == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        if (r12.wifiPassword.equals("") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f9, code lost:
    
        if (r12.mDeviceType != 2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fc, code lost:
    
        if (r13.length < 19) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fe, code lost:
    
        r0 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[11]).charAt(1);
        r4 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[12]).charAt(1);
        r3 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[13]).charAt(1);
        r2 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[14]).charAt(1);
        r5 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[15]).charAt(1);
        r6 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[16]).charAt(1);
        r7 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[17]).charAt(1);
        r13 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[18]).charAt(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ac, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append(r0);
        r1.append(r4);
        r1.append(r3);
        r1.append(r2);
        r1.append(r5);
        r1.append(r6);
        r1.append(r7);
        r1.append(r13);
        r12.wifiPassword = r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01d1, code lost:
    
        if (r12.isPasswordCorrect != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01d5, code lost:
    
        if (r12.passwordDialog != null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01d7, code lost:
    
        r12.passwordDialog = new com.cooingdv.rcufo.dialog.PasswordDialog();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01e4, code lost:
    
        if (r12.passwordDialog.isShowing() != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01e6, code lost:
    
        r12.activity.runOnUiThread(new com.cooingdv.rcufo.socket.SocketClient.RunnableC32576(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01f0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0155, code lost:
    
        r0 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[7]).charAt(1);
        r5 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[8]).charAt(1);
        r6 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[9]).charAt(1);
        r4 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[10]).charAt(1);
        r7 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[11]).charAt(1);
        r8 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[12]).charAt(1);
        r3 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[13]).charAt(1);
        r13 = com.cooingdv.rcufo.tools.BufChangeHex.byteToHex(r13[14]).charAt(1);
        r2 = r4;
        r4 = r5;
        r5 = r7;
        r7 = r3;
        r3 = r6;
        r6 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0098, code lost:
    
        if (r3 != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x009a, code lost:
    
        if (r0 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x009e, code lost:
    
        if (r12.enterPasswordDialog != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a0, code lost:
    
        r12.enterPasswordDialog = new com.cooingdv.rcufo.dialog.EnterPasswordDialog();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a7, code lost:
    
        r12.enterPasswordDialog.setHiddenCancel();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b2, code lost:
    
        if (r12.enterPasswordDialog.isShowing() != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b4, code lost:
    
        r12.activity.runOnUiThread(new com.cooingdv.rcufo.socket.SocketClient.RunnableC32554(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bf, code lost:
    
        if (r3 != 1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c1, code lost:
    
        r12.isChangePassword = true;
        r2 = r12.enterPasswordDialog;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c5, code lost:
    
        if (r2 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00cb, code lost:
    
        if (r2.isShowing() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00cd, code lost:
    
        r12.enterPasswordDialog.dismiss();
        r12.activity.runOnUiThread(new com.cooingdv.rcufo.socket.SocketClient.RunnableC32565(r12));
        r12.isRestart = true;
        stopAndRestartPlayback();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0085, code lost:
    
        if (r13[6] == 1) goto L31;
     */
    /* renamed from: lambda$startUdpTask$1$com-cooingdv-rcufo-socket-SocketClient, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    /* synthetic */ void m31848lambda$startUdpTask$1$comcooingdvrcufosocketSocketClient(byte[] r13) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.socket.SocketClient.m31848lambda$startUdpTask$1$comcooingdvrcufosocketSocketClient(byte[]):void");
    }

    private class HeartBeatTask extends TimerTask {
        private HeartBeatTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            SocketClient.this.debugSend(new byte[]{1, 1});
        }
    }

    public void debugSend(byte[] bArr) {
        this.sendLock.lock();
        UdpComm udpComm = this.udpComm;
        if (udpComm != null) {
            udpComm.send(bArr);
        }
        this.sendLock.unlock();
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void changePassword(final Activity activity) {
        if (this.enterPasswordDialog == null) {
            this.enterPasswordDialog = new EnterPasswordDialog();
        }
        this.enterPasswordDialog.setTitle();
        if (this.enterPasswordDialog.isShowing()) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.cooingdv.rcufo.socket.SocketClient.7
            @Override // java.lang.Runnable
            public void run() {
                SocketClient.this.enterPasswordDialog.show(activity.getFragmentManager(), "PASSWORD_DIALOG");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelUdpTask() {
        if (this.isSwitchingCamera) {
            return;
        }
        this.sendLock.lock();
        Timer timer = this.netSendTimer;
        if (timer != null) {
            timer.cancel();
            this.netSendTimer = null;
        }
        UdpComm udpComm = this.udpComm;
        if (udpComm != null) {
            udpComm.setCallback(null);
            this.udpComm.closeClient();
            this.udpComm = null;
        }
        this.sendLock.unlock();
    }

    public boolean isActive() {
        IjkVideoView ijkVideoView = this.mVideoView;
        return ijkVideoView != null && ijkVideoView.isPlaying();
    }

    public void switchCamera() {
        if (this.isSwitchingCamera) {
            return;
        }
        this.isRestart = true;
        if (this.switchCameraReset == 2) {
            this.mVideoView.post(new Runnable() { // from class: com.cooingdv.rcufo.socket.SocketClient.8
                @Override // java.lang.Runnable
                public void run() {
                    SocketClient.this.mVideoView.stopPlayback();
                    SocketClient.this.mVideoView.release(true);
                    SocketClient.this.mVideoView.stopBackgroundPlay();
                }
            });
        }
        boolean z = !this.isSwitchCamera;
        this.isSwitchCamera = z;
        debugSend(z ? new byte[]{6, 2} : new byte[]{6, 1});
        int i2 = this.switchCameraReset;
        if (i2 == 1) {
            this.isSwitchingCamera = true;
            this.mVideoView.post(new Runnable() { // from class: com.cooingdv.rcufo.socket.SocketClient$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SocketClient.this.m31849lambda$switchCamera$2$comcooingdvrcufosocketSocketClient();
                }
            });
        } else if (i2 == 2) {
            this.mVideoView.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.socket.SocketClient.9
                @Override // java.lang.Runnable
                public void run() {
                    SocketClient.this.mVideoView.setRender(2);
                    SocketClient.this.mVideoView.setAspectRatio(3);
                    SocketClient.this.mVideoView.setVideoPath(SocketClient.this.mVideoPath);
                    SocketClient.this.mVideoView.start();
                }
            }, 600L);
            this.isSwitchingCamera = true;
        }
    }

    /* renamed from: lambda$switchCamera$2$com-cooingdv-rcufo-socket-SocketClient, reason: not valid java name */
    /* synthetic */ void m31849lambda$switchCamera$2$comcooingdvrcufosocketSocketClient() {
        this.mVideoView.setRender(2);
        this.mVideoView.setAspectRatio(3);
        this.mVideoView.setVideoPath(this.mVideoPath);
        this.mVideoView.start();
    }

    public void start() {
        IjkVideoView ijkVideoView = this.mVideoView;
        if (ijkVideoView != null) {
            ijkVideoView.setRender(2);
            this.mVideoView.setAspectRatio(3);
            this.mVideoView.setVideoPath(this.mVideoPath);
            this.mVideoView.start();
        }
    }

    public void stop() {
        IjkVideoView ijkVideoView = this.mVideoView;
        if (ijkVideoView != null) {
            if (!ijkVideoView.isBackgroundPlayEnabled()) {
                this.mVideoView.stopPlayback();
                this.mVideoView.release(true);
                this.mVideoView.stopBackgroundPlay();
                return;
            }
            this.mVideoView.enterBackground();
        }
    }

    private void stopAndRestartPlayback() {
        this.mVideoView.post(new Runnable() { // from class: com.cooingdv.rcufo.socket.SocketClient$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SocketClient.this.m18529x6bee876b();
            }
        });
        this.mVideoView.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.socket.SocketClient$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SocketClient.this.m18530xc30c784a();
            }
        }, 500L);
    }

    /* renamed from: lambda$stopAndRestartPlayback$3$com-cooingdv-rcufo-socket-SocketClient */
    /* synthetic */ void m18529x6bee876b() {
        this.mVideoView.stopPlayback();
        this.mVideoView.release(true);
        this.mVideoView.stopBackgroundPlay();
    }

    /* renamed from: lambda$stopAndRestartPlayback$4$com-cooingdv-rcufo-socket-SocketClient */
    /* synthetic */ void m18530xc30c784a() {
        this.mVideoView.setRender(2);
        this.mVideoView.setAspectRatio(3);
        this.mVideoView.setVideoPath(this.mVideoPath);
        this.mVideoView.start();
    }
}
