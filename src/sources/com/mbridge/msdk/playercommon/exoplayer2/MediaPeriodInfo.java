package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;

/* loaded from: classes3.dex */
final class MediaPeriodInfo {
    public final long contentPositionUs;
    public final long durationUs;
    public final long endPositionUs;

    /* renamed from: id */
    public final MediaSource.MediaPeriodId f22146id;
    public final boolean isFinal;
    public final boolean isLastInTimelinePeriod;
    public final long startPositionUs;

    MediaPeriodInfo(MediaSource.MediaPeriodId mediaPeriodId, long j2, long j3, long j4, long j5, boolean z, boolean z2) {
        this.f22146id = mediaPeriodId;
        this.startPositionUs = j2;
        this.endPositionUs = j3;
        this.contentPositionUs = j4;
        this.durationUs = j5;
        this.isLastInTimelinePeriod = z;
        this.isFinal = z2;
    }

    public final MediaPeriodInfo copyWithPeriodIndex(int i2) {
        return new MediaPeriodInfo(this.f22146id.copyWithPeriodIndex(i2), this.startPositionUs, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }

    public final MediaPeriodInfo copyWithStartPositionUs(long j2) {
        return new MediaPeriodInfo(this.f22146id, j2, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }
}
