package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: Deprecated.kt */
@Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = 48)
@DebugMetadata(m29348c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m29349f = "Deprecated.kt", m29350i = {0, 0, 0}, m29351l = {53}, m29352m = "elementAtOrNull", m29353n = {"$this$consume$iv", "index", "count"}, m29354s = {"L$0", "I$0", "I$1"})
/* loaded from: classes4.dex */
final class ChannelsKt__DeprecatedKt$elementAtOrNull$1<E> extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    ChannelsKt__DeprecatedKt$elementAtOrNull$1(Continuation<? super ChannelsKt__DeprecatedKt$elementAtOrNull$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object elementAtOrNull;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        elementAtOrNull = ChannelsKt__DeprecatedKt.elementAtOrNull(null, 0, this);
        return elementAtOrNull;
    }
}
