package com.facebook.ads.redexgen.X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public interface A4 {
    void onAudioSessionId(A3 a3, int i2);

    void onAudioUnderrun(A3 a3, int i2, long j2, long j3);

    void onDecoderDisabled(A3 a3, int i2, C0640Au c0640Au);

    void onDecoderEnabled(A3 a3, int i2, C0640Au c0640Au);

    void onDecoderInitialized(A3 a3, int i2, String str, long j2);

    void onDecoderInputFormatChanged(A3 a3, int i2, Format format);

    void onDownstreamFormatChanged(A3 a3, C0716El c0716El);

    void onDrmKeysLoaded(A3 a3);

    void onDrmKeysRemoved(A3 a3);

    void onDrmKeysRestored(A3 a3);

    void onDrmSessionManagerError(A3 a3, Exception exc);

    void onDroppedVideoFrames(A3 a3, int i2, long j2);

    void onLoadError(A3 a3, C0715Ek c0715Ek, C0716El c0716El, IOException iOException, boolean z);

    void onLoadingChanged(A3 a3, boolean z);

    void onMediaPeriodCreated(A3 a3);

    void onMediaPeriodReleased(A3 a3);

    void onMetadata(A3 a3, Metadata metadata);

    void onPlaybackParametersChanged(A3 a3, C06009f c06009f);

    void onPlayerError(A3 a3, C9K c9k);

    void onPlayerStateChanged(A3 a3, boolean z, int i2);

    void onPositionDiscontinuity(A3 a3, int i2);

    void onReadingStarted(A3 a3);

    void onRenderedFirstFrame(A3 a3, Surface surface);

    void onSeekProcessed(A3 a3);

    void onSeekStarted(A3 a3);

    void onTimelineChanged(A3 a3, int i2);

    void onTracksChanged(A3 a3, TrackGroupArray trackGroupArray, GP gp);

    void onVideoSizeChanged(A3 a3, int i2, int i3, int i4, float f2);
}
