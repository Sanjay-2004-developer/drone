package com.bykv.p106vk.openvk.component.video.p107a.p119d;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.p106vk.openvk.component.video.api.C1922b;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1927c;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.C1874a;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p110b.C1880c;
import com.ironsource.sdk.constants.C7198a;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* compiled from: AndroidMediaPlayer.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.d.b */
/* loaded from: classes.dex */
public class C1914b extends AbstractC1913a {

    /* renamed from: b */
    private final MediaPlayer f6069b;

    /* renamed from: c */
    private final a f6070c;

    /* renamed from: d */
    private C1874a f6071d;

    /* renamed from: e */
    private Surface f6072e;

    /* renamed from: f */
    private final Object f6073f;

    /* renamed from: g */
    private volatile boolean f6074g;

    public C1914b() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.f6073f = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.f6069b = mediaPlayer;
        }
        m10391a(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable th) {
            C1935c.m10700c("CSJ_VIDEO", "setAudioStreamType error: ", th);
        }
        this.f6070c = new a(this);
        m10393p();
    }

    /* renamed from: a */
    private void m10391a(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object newInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(C1924c.m10523a(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(newInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, newInstance, null);
            } catch (Throwable th) {
                try {
                    C1935c.m10700c("CSJ_VIDEO", "subtitleInstance error: ", th);
                } finally {
                    declaredField.setAccessible(false);
                }
            }
        } catch (Throwable th2) {
            C1935c.m10700c("CSJ_VIDEO", "setSubtitleController error: ", th2);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10397a(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.f6073f) {
            try {
                if (!this.f6074g && surfaceHolder != null && surfaceHolder.getSurface() != null && this.f6061a) {
                    this.f6069b.setDisplay(surfaceHolder);
                }
            } finally {
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10396a(Surface surface) {
        m10394q();
        this.f6072e = surface;
        this.f6069b.setSurface(surface);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10398a(C1922b c1922b) throws Throwable {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f6069b.setPlaybackParams(this.f6069b.getPlaybackParams().setSpeed(c1922b.m10521a()));
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10401a(String str) throws Throwable {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase(C7198a.h.f17585b)) {
            this.f6069b.setDataSource(parse.getPath());
        } else {
            this.f6069b.setDataSource(str);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10400a(FileDescriptor fileDescriptor) throws Throwable {
        this.f6069b.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public synchronized void mo10399a(C1927c c1927c) {
        this.f6071d = C1874a.m10114a(C1924c.m10523a(), c1927c);
        C1880c.m10170a(c1927c);
        this.f6069b.setDataSource(this.f6071d);
    }

    /* renamed from: o */
    private void m10392o() {
        C1874a c1874a;
        if (Build.VERSION.SDK_INT < 23 || (c1874a = this.f6071d) == null) {
            return;
        }
        try {
            c1874a.close();
        } catch (Throwable th) {
            C1935c.m10700c("CSJ_VIDEO", "releaseMediaDataSource error: ", th);
        }
        this.f6071d = null;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: e */
    public void mo10405e() throws Throwable {
        this.f6069b.start();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: f */
    public void mo10406f() throws Throwable {
        this.f6069b.stop();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: g */
    public void mo10407g() throws Throwable {
        this.f6069b.pause();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: h */
    public void mo10408h() {
        MediaPlayer mediaPlayer = this.f6069b;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: b */
    public void mo10402b(boolean z) throws Throwable {
        this.f6069b.setScreenOnWhilePlaying(z);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: a */
    public void mo10395a(long j2, int i2) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            this.f6069b.seekTo((int) j2);
            return;
        }
        if (i2 == 0) {
            this.f6069b.seekTo((int) j2, 0);
            return;
        }
        if (i2 == 1) {
            this.f6069b.seekTo((int) j2, 1);
            return;
        }
        if (i2 == 2) {
            this.f6069b.seekTo((int) j2, 2);
        } else if (i2 == 3) {
            this.f6069b.seekTo((int) j2, 3);
        } else {
            this.f6069b.seekTo((int) j2);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: i */
    public long mo10409i() {
        try {
            return this.f6069b.getCurrentPosition();
        } catch (Throwable th) {
            C1935c.m10700c("CSJ_VIDEO", "getCurrentPosition error: ", th);
            return 0L;
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: j */
    public long mo10410j() {
        try {
            return this.f6069b.getDuration();
        } catch (Throwable th) {
            C1935c.m10700c("CSJ_VIDEO", "getDuration error: ", th);
            return 0L;
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: k */
    public void mo10411k() throws Throwable {
        synchronized (this.f6073f) {
            if (!this.f6074g) {
                this.f6069b.release();
                this.f6074g = true;
                m10394q();
                m10392o();
                m10375a();
                m10393p();
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: l */
    public void mo10412l() throws Throwable {
        try {
            this.f6069b.reset();
        } catch (Throwable th) {
            C1935c.m10700c("CSJ_VIDEO", "reset error: ", th);
        }
        m10392o();
        m10375a();
        m10393p();
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: c */
    public void mo10403c(boolean z) throws Throwable {
        this.f6069b.setLooping(z);
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: d */
    public void mo10404d(boolean z) throws Throwable {
        MediaPlayer mediaPlayer = this.f6069b;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: m */
    public int mo10413m() {
        MediaPlayer mediaPlayer = this.f6069b;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.p106vk.openvk.component.video.p107a.p119d.InterfaceC1915c
    /* renamed from: n */
    public int mo10414n() {
        MediaPlayer mediaPlayer = this.f6069b;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    /* renamed from: p */
    private void m10393p() {
        this.f6069b.setOnPreparedListener(this.f6070c);
        this.f6069b.setOnBufferingUpdateListener(this.f6070c);
        this.f6069b.setOnCompletionListener(this.f6070c);
        this.f6069b.setOnSeekCompleteListener(this.f6070c);
        this.f6069b.setOnVideoSizeChangedListener(this.f6070c);
        this.f6069b.setOnErrorListener(this.f6070c);
        this.f6069b.setOnInfoListener(this.f6070c);
    }

    /* compiled from: AndroidMediaPlayer.java */
    /* renamed from: com.bykv.vk.openvk.component.video.a.d.b$a */
    private static class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {

        /* renamed from: a */
        private final WeakReference<C1914b> f6075a;

        public a(C1914b c1914b) {
            this.f6075a = new WeakReference<>(c1914b);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                C1935c.m10695b("CSJ_VIDEO", "onInfo: ");
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    return c1914b.m10388b(i2, i3);
                }
                return false;
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onInfo error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                C1935c.m10697b("CSJ_VIDEO", "onError: ", Integer.valueOf(i2), Integer.valueOf(i3));
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    return c1914b.m10386a(i2, i3);
                }
                return false;
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onError error: ", th);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    c1914b.m10377a(i2, i3, 1, 1);
                }
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onVideoSizeChanged error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    c1914b.m10390d();
                }
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onSeekComplete error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
            try {
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    c1914b.m10376a(i2);
                }
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onBufferingUpdate error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    c1914b.m10389c();
                }
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onCompletion error: ", th);
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                C1914b c1914b = this.f6075a.get();
                if (c1914b != null) {
                    c1914b.m10387b();
                }
            } catch (Throwable th) {
                C1935c.m10700c("CSJ_VIDEO", "AndroidMediaPlayerListenerHolder.onPrepared error: ", th);
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        m10394q();
    }

    /* renamed from: q */
    private void m10394q() {
        try {
            Surface surface = this.f6072e;
            if (surface != null) {
                surface.release();
                this.f6072e = null;
            }
        } catch (Throwable unused) {
        }
    }
}
