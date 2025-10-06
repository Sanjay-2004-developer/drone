package com.facebook.ads.redexgen.p284X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.A4 */
/* loaded from: assets/audience_network.dex */
public interface InterfaceC3913A4 {
    void onAudioSessionId(C3912A3 c3912a3, int i2);

    void onAudioUnderrun(C3912A3 c3912a3, int i2, long j2, long j3);

    void onDecoderDisabled(C3912A3 c3912a3, int i2, C3965Au c3965Au);

    void onDecoderEnabled(C3912A3 c3912a3, int i2, C3965Au c3965Au);

    void onDecoderInitialized(C3912A3 c3912a3, int i2, String str, long j2);

    void onDecoderInputFormatChanged(C3912A3 c3912a3, int i2, Format format);

    void onDownstreamFormatChanged(C3912A3 c3912a3, C4183El c4183El);

    void onDrmKeysLoaded(C3912A3 c3912a3);

    void onDrmKeysRemoved(C3912A3 c3912a3);

    void onDrmKeysRestored(C3912A3 c3912a3);

    void onDrmSessionManagerError(C3912A3 c3912a3, Exception exc);

    void onDroppedVideoFrames(C3912A3 c3912a3, int i2, long j2);

    void onLoadError(C3912A3 c3912a3, C4182Ek c4182Ek, C4183El c4183El, IOException iOException, boolean z);

    void onLoadingChanged(C3912A3 c3912a3, boolean z);

    void onMediaPeriodCreated(C3912A3 c3912a3);

    void onMediaPeriodReleased(C3912A3 c3912a3);

    void onMetadata(C3912A3 c3912a3, Metadata metadata);

    void onPlaybackParametersChanged(C3912A3 c3912a3, C38889f c38889f);

    void onPlayerError(C3912A3 c3912a3, C38689K c38689k);

    void onPlayerStateChanged(C3912A3 c3912a3, boolean z, int i2);

    void onPositionDiscontinuity(C3912A3 c3912a3, int i2);

    void onReadingStarted(C3912A3 c3912a3);

    void onRenderedFirstFrame(C3912A3 c3912a3, Surface surface);

    void onSeekProcessed(C3912A3 c3912a3);

    void onSeekStarted(C3912A3 c3912a3);

    void onTimelineChanged(C3912A3 c3912a3, int i2);

    void onTracksChanged(C3912A3 c3912a3, TrackGroupArray trackGroupArray, C4281GP c4281gp);

    void onVideoSizeChanged(C3912A3 c3912a3, int i2, int i3, int i4, float f2);
}
