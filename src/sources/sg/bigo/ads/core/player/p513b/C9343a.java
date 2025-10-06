package sg.bigo.ads.core.player.p513b;

import android.media.MediaPlayer;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: sg.bigo.ads.core.player.b.a */
/* loaded from: classes4.dex */
public final class C9343a implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: a */
    MediaPlayer f27854a;

    /* renamed from: b */
    a f27855b;

    /* renamed from: d */
    boolean f27857d;

    /* renamed from: e */
    boolean f27858e;

    /* renamed from: h */
    private long f27861h;

    /* renamed from: c */
    int f27856c = 0;

    /* renamed from: f */
    final Runnable f27859f = new Runnable() { // from class: sg.bigo.ads.core.player.b.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (C9343a.this.f27855b != null) {
                C9343a.this.f27855b.mo31570e();
            }
            if (C9343a.this.f27856c == 3 || C9343a.this.f27856c == 4 || C9343a.this.f27856c == 5) {
                return;
            }
            C9060c.m30440a(2, C9343a.this.f27859f, 500L);
        }
    };

    /* renamed from: i */
    private boolean f27862i = false;

    /* renamed from: g */
    boolean f27860g = false;

    /* renamed from: sg.bigo.ads.core.player.b.a$a */
    public interface a {
        /* renamed from: a */
        void mo31562a();

        /* renamed from: a */
        void mo31563a(int i2, String str);

        /* renamed from: a */
        void mo31564a(MediaPlayer mediaPlayer);

        /* renamed from: a */
        boolean mo31565a(int i2);

        /* renamed from: a */
        boolean mo31566a(int i2, int i3);

        /* renamed from: b */
        void mo31567b();

        /* renamed from: c */
        void mo31568c();

        /* renamed from: d */
        void mo31569d();

        /* renamed from: e */
        void mo31570e();

        /* renamed from: f */
        void mo31571f();

        /* renamed from: g */
        void mo31572g();
    }

    public C9343a() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f27854a = mediaPlayer;
        mediaPlayer.setOnCompletionListener(this);
        this.f27854a.setOnErrorListener(this);
        this.f27854a.setOnInfoListener(this);
        this.f27854a.setOnPreparedListener(this);
        this.f27854a.setOnVideoSizeChangedListener(this);
        this.f27854a.setOnBufferingUpdateListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m31549b(String str) {
        try {
            if (!this.f27858e) {
                C9080a.m30535b("MediaPlayerWrapper", "Surface is not available, setDataSource cancel");
                return false;
            }
            C9080a.m30531a(0, 3, "MediaPlayerWrapper", "player setDataSource, path = ".concat(String.valueOf(str)));
            this.f27854a.reset();
            this.f27854a.setDataSource(str);
            return true;
        } catch (IOException | IllegalArgumentException | IllegalStateException | SecurityException e2) {
            C9080a.m30532a(0, "MediaPlayerWrapper", "Player setDataSource failed");
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31566a(1, IMediaPlayer.MEDIA_ERROR_IO);
                this.f27855b.mo31563a(9, Log.getStackTraceString(e2));
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public boolean m31552g() {
        try {
            C9080a.m30531a(0, 3, "MediaPlayerWrapper", "prepareAsync");
            this.f27861h = SystemClock.elapsedRealtime();
            this.f27854a.prepareAsync();
            return true;
        } catch (IllegalStateException e2) {
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31563a(10, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(0, "MediaPlayerWrapper", "Player prepareAsync failed");
            return false;
        }
    }

    /* renamed from: a */
    public final void m31553a(final String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            C9080a.m30532a(0, "MediaPlayerWrapper", "invalidate file path, set data source failed");
        } else {
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.player.b.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C9343a.this.m31549b(str)) {
                        C9343a.this.m31552g();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public final boolean m31554a() {
        try {
            if (this.f27857d && this.f27858e) {
                if (this.f27854a.isPlaying()) {
                    C9080a.m30531a(0, 3, "MediaPlayerWrapper", "startAd but is playing, return.");
                    return true;
                }
                this.f27854a.start();
                if (!this.f27862i) {
                    this.f27862i = true;
                    a aVar = this.f27855b;
                    if (aVar != null) {
                        aVar.mo31562a();
                    }
                }
                this.f27856c = 2;
                C9080a.m30531a(0, 3, "MediaPlayerWrapper", "startAd play called ");
                C9060c.m30441a(this.f27859f);
                C9060c.m30439a(2, this.f27859f);
                a aVar2 = this.f27855b;
                if (aVar2 != null) {
                    aVar2.mo31567b();
                }
                return true;
            }
            C9080a.m30535b("MediaPlayerWrapper", "Surface is not available or player unprepared, do start play cancel");
            return false;
        } catch (IllegalStateException e2) {
            a aVar3 = this.f27855b;
            if (aVar3 != null) {
                aVar3.mo31563a(3, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(1, "MediaPlayerWrapper", "Failed to play video: " + e2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m31555a(int i2) {
        try {
            C9080a.m30531a(0, 3, "MediaPlayerWrapper", "seekTo : ".concat(String.valueOf(i2)));
            this.f27854a.seekTo(i2);
            return true;
        } catch (IllegalStateException e2) {
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31563a(1, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(1, "MediaPlayerWrapper", "The video failed to seek:" + e2.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m31556a(boolean z) {
        try {
            if (z) {
                this.f27854a.setVolume(0.0f, 0.0f);
            } else {
                this.f27854a.setVolume(1.0f, 1.0f);
            }
        } catch (IllegalStateException e2) {
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31563a(14, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(1, "MediaPlayerWrapper", "The video failed to set volume: " + e2.getMessage());
        }
        return z;
    }

    /* renamed from: b */
    public final boolean m31557b() {
        try {
            this.f27854a.pause();
            C9060c.m30441a(this.f27859f);
            this.f27856c = 3;
            C9080a.m30531a(0, 3, "MediaPlayerWrapper", "pauseAd play");
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31568c();
            }
            return true;
        } catch (IllegalStateException e2) {
            a aVar2 = this.f27855b;
            if (aVar2 != null) {
                aVar2.mo31563a(4, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(1, "MediaPlayerWrapper", "Failed to pause video: " + e2.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public final int m31558c() {
        try {
            if (this.f27857d) {
                return this.f27854a.getCurrentPosition();
            }
            C9080a.m30532a(0, "MediaPlayerWrapper", "getCurrentPosition failed，not initialize or release already");
            return 0;
        } catch (IllegalStateException e2) {
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31563a(5, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(0, "MediaPlayerWrapper", "getCurrentPosition IllegalStateException");
            return 0;
        }
    }

    /* renamed from: d */
    public final boolean m31559d() {
        try {
            this.f27854a.stop();
            C9060c.m30441a(this.f27859f);
            this.f27856c = 4;
            C9080a.m30531a(0, 3, "MediaPlayerWrapper", "stop play");
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31569d();
            }
            return true;
        } catch (IllegalStateException e2) {
            a aVar2 = this.f27855b;
            if (aVar2 != null) {
                aVar2.mo31563a(6, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(1, "MediaPlayerWrapper", "Failed to stop video: " + e2.getMessage());
            return false;
        }
    }

    /* renamed from: e */
    public final void m31560e() {
        try {
            this.f27854a.release();
            this.f27860g = true;
            C9060c.m30441a(this.f27859f);
        } catch (IllegalStateException e2) {
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31563a(7, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(0, "MediaPlayerWrapper", "player release IllegalStateException");
        }
        this.f27856c = 0;
        this.f27857d = false;
        C9080a.m30531a(0, 3, "MediaPlayerWrapper", "player release called");
    }

    /* renamed from: f */
    public final int m31561f() {
        try {
            if (this.f27857d) {
                return this.f27854a.getDuration();
            }
            C9080a.m30532a(0, "MediaPlayerWrapper", "getDuration failed，not initialize or release already");
            return 0;
        } catch (IllegalStateException e2) {
            a aVar = this.f27855b;
            if (aVar != null) {
                aVar.mo31563a(8, Log.getStackTraceString(e2));
            }
            C9080a.m30532a(0, "MediaPlayerWrapper", "getDuration IllegalStateException");
            return 0;
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
        C9080a.m30531a(0, 3, "MediaPlayerWrapper", "onBufferingUpdate percent = ".concat(String.valueOf(i2)));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        C9060c.m30441a(this.f27859f);
        a aVar = this.f27855b;
        if (aVar != null) {
            this.f27856c = 5;
            aVar.mo31571f();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        a aVar = this.f27855b;
        if (aVar != null) {
            return aVar.mo31566a(i2, i3);
        }
        C9060c.m30441a(this.f27859f);
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
        a aVar = this.f27855b;
        if (aVar != null) {
            return aVar.mo31565a(i2);
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        if (!this.f27858e) {
            C9080a.m30535b("MediaPlayerWrapper", "Surface is not available, do prepare cancel");
            return;
        }
        this.f27856c = 1;
        this.f27857d = true;
        C9080a.m30531a(0, 3, "MediaPlayerWrapper", "onPrepared called cost = " + (SystemClock.elapsedRealtime() - this.f27861h));
        a aVar = this.f27855b;
        if (aVar != null) {
            aVar.mo31564a(mediaPlayer);
        }
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
        a aVar = this.f27855b;
        if (aVar != null) {
            aVar.mo31572g();
        }
    }
}
