package com.cooingdv.rcufo.thread;

import android.content.Context;
import com.cooingdv.rcufo.interfaces.OnMjpegListener;
import com.cooingdv.rcufo.models.VideoModel;
import com.cooingdv.rcufo.utils.Dbug;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes2.dex */
public class MjpegThread extends Thread {
    private static final String tag = "MjpegThread";
    private int[] argb;
    private int fakeHeight;
    private int fakeWidth;
    private int fps;
    private int jHeight;
    private int jWidth;
    private Context mContext;
    private OnMjpegListener mOnMjpegListener;
    private Timer timer;
    private VideoModel videoModel;
    private byte[] yuv42sp;
    private int fakeResolution = 0;
    private boolean isVideoThreadRunning = false;
    private final LinkedBlockingQueue<byte[]> mBufList = new LinkedBlockingQueue<>(5);
    private volatile boolean isWaiting = false;
    private boolean isTurnBitmap = false;
    private final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();
    private int encodeTime = 1;
    private int encodeEnd = 1;
    private boolean isPortrait = false;
    private boolean isSavePicture = false;
    private boolean isSetRotate = false;
    private boolean isRotate = false;
    private int focusScale = 0;
    private float focusMoveX = 0.0f;
    private float focusMoveY = 0.0f;
    private float scaleRotate = 1.0f;
    private String photoPath = "";

    public MjpegThread(Context context) {
        this.mContext = context;
    }

    public void setOnMjpegListener(OnMjpegListener onMjpegListener) {
        this.mOnMjpegListener = onMjpegListener;
    }

    public void drawBitmap(byte[] bArr) {
        addData(bArr);
    }

    public void setFakeResolution(int i2) {
        this.fakeResolution = i2;
    }

    public int getContrastCompressWidth() {
        return this.jWidth;
    }

    public int getContrastCompressHeight() {
        return this.jHeight;
    }

    public void setInitTurnBitmap(boolean z) {
        this.isTurnBitmap = z;
    }

    public void setTurnBitmap(boolean z) {
        this.isTurnBitmap = z;
    }

    public void setModel(VideoModel videoModel) {
        this.videoModel = videoModel;
    }

    public void setFps(int i2) {
        this.fps = i2;
    }

    public void setFocusScale(int i2) {
        this.focusScale = i2;
        if (i2 <= 1) {
            this.focusMoveX = 0.0f;
            this.focusMoveY = 0.0f;
        }
    }

    public void setFocusMove(float f2, float f3) {
        if (this.focusScale <= 1) {
            return;
        }
        this.focusMoveX = f2;
        this.focusMoveY = f3;
    }

    public boolean getTurnBitmap() {
        return this.isTurnBitmap;
    }

    public void savePicture(String str) {
        this.photoPath = str;
        this.isSavePicture = true;
    }

    public void setRotate() {
        this.isSetRotate = true;
    }

    public void setPortrait(boolean z) {
        this.isPortrait = z;
    }

    public boolean isPortrait() {
        return this.isPortrait;
    }

    void addData(byte[] bArr) {
        if (this.mBufList.remainingCapacity() <= 1) {
            this.mBufList.poll();
        }
        try {
            this.mBufList.put(bArr);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        if (this.isWaiting) {
            synchronized (this.mBufList) {
                this.mBufList.notify();
            }
        }
    }

    void stopRunning() {
        this.isVideoThreadRunning = false;
        synchronized (this.mBufList) {
            this.mBufList.notify();
            this.mBufList.clear();
        }
    }

    void openTimer() {
        if (this.timer != null || this.fps == 0) {
            return;
        }
        Dbug.m18532e("fps=", "" + this.fps);
        Timer timer = new Timer();
        this.timer = timer;
        timer.schedule(new TimerTask() { // from class: com.cooingdv.rcufo.thread.MjpegThread.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (MjpegThread.this.yuv42sp == null || MjpegThread.this.yuv42sp.length == 0) {
                    return;
                }
                MjpegThread.this.videoModel.offerEncoder(MjpegThread.this.yuv42sp);
            }
        }, 100L, 1000 / this.fps);
    }

    void cancelTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0345  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.thread.MjpegThread.run():void");
    }

    /* renamed from: lambda$run$0$com-cooingdv-rcufo-thread-MjpegThread, reason: not valid java name */
    /* synthetic */ void m31850lambda$run$0$comcooingdvrcufothreadMjpegThread() {
        int i2 = this.encodeTime + 1;
        this.encodeTime = i2;
        int i3 = this.fakeWidth;
        int i4 = this.fakeHeight;
        byte[] bArr = new byte[((i3 * i4) * 3) / 2];
        byte[] bArr2 = new byte[((i3 * i4) * 3) / 2];
        this.videoModel.encodeYUV420SP(bArr, bArr2, this.argb, i3, i4);
        int i5 = this.encodeEnd + 1;
        this.encodeEnd = i5;
        if (i5 <= i2) {
            if (this.videoModel.isYUV420P()) {
                this.yuv42sp = bArr2;
                return;
            } else {
                this.yuv42sp = bArr;
                return;
            }
        }
        Dbug.m18532e(tag + "Wrong", "start:" + this.encodeTime + "end:" + this.encodeEnd);
    }

    public void release() {
        stopRunning();
    }
}
