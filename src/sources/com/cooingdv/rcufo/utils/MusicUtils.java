package com.cooingdv.rcufo.utils;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.net.Uri;
import android.provider.MediaStore;
import com.cooingdv.rcufo.beans.Music;
import com.cooingdv.rcufo.interfaces.OnMusicPlayListener;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicUtils {
    private List<Music> list;
    private Context mContext;
    private MediaPlayer mediaPlayer;
    private List<OnMusicPlayListener> onMusicPlayListeners = new ArrayList();
    private Music song;

    public MusicUtils(Context context) {
        this.mContext = context;
    }

    public void setOnMusicPlayListener(OnMusicPlayListener onMusicPlayListener) {
        if (onMusicPlayListener != null) {
            this.onMusicPlayListeners.add(onMusicPlayListener);
        }
    }

    public List<Music> getMusic() {
        this.list = new ArrayList();
        Cursor query = this.mContext.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, null, null, "is_music");
        if (query != null) {
            while (query.moveToNext()) {
                Music music = new Music();
                this.song = music;
                music.setSong(query.getString(query.getColumnIndexOrThrow("_display_name")));
                this.song.setSinger(query.getString(query.getColumnIndexOrThrow("artist")));
                this.song.setPath(query.getString(query.getColumnIndexOrThrow("_data")));
                this.song.setDuration(query.getInt(query.getColumnIndexOrThrow(IronSourceConstants.EVENTS_DURATION)));
                this.song.setSize(query.getLong(query.getColumnIndexOrThrow("_size")));
                if (this.song.getSize() > 800000) {
                    if (this.song.getSong().contains("-")) {
                        String[] split = this.song.getSong().split("-");
                        this.song.setSinger(split[0]);
                        this.song.setSong(split[1]);
                    }
                    this.list.add(this.song);
                }
            }
        }
        query.close();
        return this.list;
    }

    public void play(String str) {
        List<OnMusicPlayListener> list;
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        if (isPlaying() && (list = this.onMusicPlayListeners) != null && list.size() > 0) {
            Iterator<OnMusicPlayListener> it = this.onMusicPlayListeners.iterator();
            while (it.hasNext()) {
                it.next().onPlay();
            }
        }
        try {
            this.mediaPlayer.reset();
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.prepareAsync();
            this.mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.cooingdv.rcufo.utils.MusicUtils.1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    mediaPlayer.stop();
                    if (MusicUtils.this.onMusicPlayListeners == null || MusicUtils.this.onMusicPlayListeners.size() <= 0) {
                        return;
                    }
                    Iterator it2 = MusicUtils.this.onMusicPlayListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnMusicPlayListener) it2.next()).onCompleted();
                    }
                }
            });
            this.mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.cooingdv.rcufo.utils.MusicUtils.2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    mediaPlayer.start();
                }
            });
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void play(Uri uri) {
        List<OnMusicPlayListener> list;
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        if (isPlaying() && (list = this.onMusicPlayListeners) != null && list.size() > 0) {
            Iterator<OnMusicPlayListener> it = this.onMusicPlayListeners.iterator();
            while (it.hasNext()) {
                it.next().onPlay();
            }
        }
        try {
            this.mediaPlayer.reset();
            this.mediaPlayer.setDataSource(this.mContext, uri);
            this.mediaPlayer.prepareAsync();
            this.mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.cooingdv.rcufo.utils.MusicUtils.3
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    mediaPlayer.stop();
                    if (MusicUtils.this.onMusicPlayListeners == null || MusicUtils.this.onMusicPlayListeners.size() <= 0) {
                        return;
                    }
                    Iterator it2 = MusicUtils.this.onMusicPlayListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnMusicPlayListener) it2.next()).onCompleted();
                    }
                }
            });
            this.mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.cooingdv.rcufo.utils.MusicUtils.4
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    mediaPlayer.start();
                }
            });
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void play(AssetManager assetManager, int i2, String str) {
        List<OnMusicPlayListener> list;
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        if (isPlaying() && (list = this.onMusicPlayListeners) != null && list.size() > 0) {
            Iterator<OnMusicPlayListener> it = this.onMusicPlayListeners.iterator();
            while (it.hasNext()) {
                it.next().onPlay();
            }
        }
        try {
            this.mediaPlayer.reset();
            AssetFileDescriptor openFd = assetManager.openFd("music/" + str);
            this.mediaPlayer.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
            this.mediaPlayer.prepareAsync();
            this.mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.cooingdv.rcufo.utils.MusicUtils.5
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    mediaPlayer.stop();
                    if (MusicUtils.this.onMusicPlayListeners == null || MusicUtils.this.onMusicPlayListeners.size() <= 0) {
                        return;
                    }
                    Iterator it2 = MusicUtils.this.onMusicPlayListeners.iterator();
                    while (it2.hasNext()) {
                        ((OnMusicPlayListener) it2.next()).onCompleted();
                    }
                }
            });
            this.mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.cooingdv.rcufo.utils.MusicUtils.6
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    mediaPlayer.start();
                }
            });
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void setComposeMusic(String str) {
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        this.mediaPlayer.reset();
        try {
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.setAudioStreamType(3);
            this.mediaPlayer.prepare();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void setComposeMusic(AssetManager assetManager, int i2, String str) {
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        this.mediaPlayer.reset();
        try {
            AssetFileDescriptor openFd = assetManager.openFd("music/" + str);
            this.mediaPlayer.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
            this.mediaPlayer.setAudioStreamType(3);
            this.mediaPlayer.prepare();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void pause() {
        if (isPlaying()) {
            this.mediaPlayer.pause();
        }
    }

    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public int getDuration() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getDuration();
        }
        return 0;
    }

    public int getCurrentPosition() {
        if (isPlaying()) {
            return this.mediaPlayer.getCurrentPosition();
        }
        return 0;
    }

    public void seekToPosition(int i2) {
        if (isPlaying()) {
            this.mediaPlayer.seekTo(i2);
        }
    }

    public void restart() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
            List<OnMusicPlayListener> list = this.onMusicPlayListeners;
            if (list == null || list.size() <= 0) {
                return;
            }
            Iterator<OnMusicPlayListener> it = this.onMusicPlayListeners.iterator();
            while (it.hasNext()) {
                it.next().onPlay();
            }
        }
    }

    public void stop() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.mediaPlayer.release();
        }
    }

    public static String formatTime(int i2) {
        int i3 = i2 / 1000;
        int i4 = i3 % 60;
        if (i4 < 10) {
            return (i3 / 60) + ":0" + i4;
        }
        return (i3 / 60) + ":" + i4;
    }
}
