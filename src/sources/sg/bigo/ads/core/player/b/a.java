package sg.bigo.ads.core.player.b;

import android.media.MediaPlayer;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import sg.bigo.ads.common.utils.q;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes4.dex */
public final class a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: a, reason: collision with root package name */
    MediaPlayer f19968a;

    /* renamed from: b, reason: collision with root package name */
    InterfaceC0375a f19969b;

    /* renamed from: d, reason: collision with root package name */
    boolean f19971d;

    /* renamed from: e, reason: collision with root package name */
    boolean f19972e;

    /* renamed from: h, reason: collision with root package name */
    private long f19975h;

    /* renamed from: c, reason: collision with root package name */
    int f19970c = 0;

    /* renamed from: f, reason: collision with root package name */
    final Runnable f19973f = new Runnable() { // from class: sg.bigo.ads.core.player.b.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (a.this.f19969b != null) {
                a.this.f19969b.e();
            }
            if (a.this.f19970c == 3 || a.this.f19970c == 4 || a.this.f19970c == 5) {
                return;
            }
            sg.bigo.ads.common.f.c.a(2, a.this.f19973f, 500L);
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private boolean f19976i = false;

    /* renamed from: g, reason: collision with root package name */
    boolean f19974g = false;

    /* renamed from: sg.bigo.ads.core.player.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0375a {
        void a();

        void a(int i2, String str);

        void a(MediaPlayer mediaPlayer);

        boolean a(int i2);

        boolean a(int i2, int i3);

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    public a() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f19968a = mediaPlayer;
        mediaPlayer.setOnCompletionListener(this);
        this.f19968a.setOnErrorListener(this);
        this.f19968a.setOnInfoListener(this);
        this.f19968a.setOnPreparedListener(this);
        this.f19968a.setOnVideoSizeChangedListener(this);
        this.f19968a.setOnBufferingUpdateListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        try {
            if (!this.f19972e) {
                sg.bigo.ads.common.k.a.b("MediaPlayerWrapper", "Surface is not available, setDataSource cancel");
                return false;
            }
            sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "player setDataSource, path = ".concat(String.valueOf(str)));
            this.f19968a.reset();
            this.f19968a.setDataSource(str);
            return true;
        } catch (IOException | IllegalArgumentException | IllegalStateException | SecurityException e2) {
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "Player setDataSource failed");
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(1, IMediaPlayer.MEDIA_ERROR_IO);
                this.f19969b.a(9, Log.getStackTraceString(e2));
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        try {
            sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "prepareAsync");
            this.f19975h = SystemClock.elapsedRealtime();
            this.f19968a.prepareAsync();
            return true;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(10, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "Player prepareAsync failed");
            return false;
        }
    }

    public final void a(final String str) {
        if (q.a((CharSequence) str)) {
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "invalidate file path, set data source failed");
        } else {
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.b.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (a.this.b(str)) {
                        a.this.g();
                    }
                }
            });
        }
    }

    public final boolean a() {
        try {
            if (this.f19971d && this.f19972e) {
                if (this.f19968a.isPlaying()) {
                    sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "startAd but is playing, return.");
                    return true;
                }
                this.f19968a.start();
                if (!this.f19976i) {
                    this.f19976i = true;
                    InterfaceC0375a interfaceC0375a = this.f19969b;
                    if (interfaceC0375a != null) {
                        interfaceC0375a.a();
                    }
                }
                this.f19970c = 2;
                sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "startAd play called ");
                sg.bigo.ads.common.f.c.a(this.f19973f);
                sg.bigo.ads.common.f.c.a(2, this.f19973f);
                InterfaceC0375a interfaceC0375a2 = this.f19969b;
                if (interfaceC0375a2 != null) {
                    interfaceC0375a2.b();
                }
                return true;
            }
            sg.bigo.ads.common.k.a.b("MediaPlayerWrapper", "Surface is not available or player unprepared, do start play cancel");
            return false;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a3 = this.f19969b;
            if (interfaceC0375a3 != null) {
                interfaceC0375a3.a(3, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(1, "MediaPlayerWrapper", "Failed to play video: " + e2.getMessage());
            return false;
        }
    }

    public final boolean a(int i2) {
        try {
            sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "seekTo : ".concat(String.valueOf(i2)));
            this.f19968a.seekTo(i2);
            return true;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(1, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(1, "MediaPlayerWrapper", "The video failed to seek:" + e2.getMessage());
            return false;
        }
    }

    public final boolean a(boolean z) {
        try {
            if (z) {
                this.f19968a.setVolume(0.0f, 0.0f);
            } else {
                this.f19968a.setVolume(1.0f, 1.0f);
            }
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(14, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(1, "MediaPlayerWrapper", "The video failed to set volume: " + e2.getMessage());
        }
        return z;
    }

    public final boolean b() {
        try {
            this.f19968a.pause();
            sg.bigo.ads.common.f.c.a(this.f19973f);
            this.f19970c = 3;
            sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "pauseAd play");
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.c();
            }
            return true;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a2 = this.f19969b;
            if (interfaceC0375a2 != null) {
                interfaceC0375a2.a(4, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(1, "MediaPlayerWrapper", "Failed to pause video: " + e2.getMessage());
            return false;
        }
    }

    public final int c() {
        try {
            if (this.f19971d) {
                return this.f19968a.getCurrentPosition();
            }
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "getCurrentPosition failed，not initialize or release already");
            return 0;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(5, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "getCurrentPosition IllegalStateException");
            return 0;
        }
    }

    public final boolean d() {
        try {
            this.f19968a.stop();
            sg.bigo.ads.common.f.c.a(this.f19973f);
            this.f19970c = 4;
            sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "stop play");
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.d();
            }
            return true;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a2 = this.f19969b;
            if (interfaceC0375a2 != null) {
                interfaceC0375a2.a(6, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(1, "MediaPlayerWrapper", "Failed to stop video: " + e2.getMessage());
            return false;
        }
    }

    public final void e() {
        try {
            this.f19968a.release();
            this.f19974g = true;
            sg.bigo.ads.common.f.c.a(this.f19973f);
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(7, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "player release IllegalStateException");
        }
        this.f19970c = 0;
        this.f19971d = false;
        sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "player release called");
    }

    public final int f() {
        try {
            if (this.f19971d) {
                return this.f19968a.getDuration();
            }
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "getDuration failed，not initialize or release already");
            return 0;
        } catch (IllegalStateException e2) {
            InterfaceC0375a interfaceC0375a = this.f19969b;
            if (interfaceC0375a != null) {
                interfaceC0375a.a(8, Log.getStackTraceString(e2));
            }
            sg.bigo.ads.common.k.a.a(0, "MediaPlayerWrapper", "getDuration IllegalStateException");
            return 0;
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
        sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "onBufferingUpdate percent = ".concat(String.valueOf(i2)));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        sg.bigo.ads.common.f.c.a(this.f19973f);
        InterfaceC0375a interfaceC0375a = this.f19969b;
        if (interfaceC0375a != null) {
            this.f19970c = 5;
            interfaceC0375a.f();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        InterfaceC0375a interfaceC0375a = this.f19969b;
        if (interfaceC0375a != null) {
            return interfaceC0375a.a(i2, i3);
        }
        sg.bigo.ads.common.f.c.a(this.f19973f);
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
        InterfaceC0375a interfaceC0375a = this.f19969b;
        if (interfaceC0375a != null) {
            return interfaceC0375a.a(i2);
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        if (!this.f19972e) {
            sg.bigo.ads.common.k.a.b("MediaPlayerWrapper", "Surface is not available, do prepare cancel");
            return;
        }
        this.f19970c = 1;
        this.f19971d = true;
        sg.bigo.ads.common.k.a.a(0, 3, "MediaPlayerWrapper", "onPrepared called cost = " + (SystemClock.elapsedRealtime() - this.f19975h));
        InterfaceC0375a interfaceC0375a = this.f19969b;
        if (interfaceC0375a != null) {
            interfaceC0375a.a(mediaPlayer);
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
        InterfaceC0375a interfaceC0375a = this.f19969b;
        if (interfaceC0375a != null) {
            interfaceC0375a.g();
        }
    }
}
