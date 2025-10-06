package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: BufferedChannel.kt */
@Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = 48)
@DebugMetadata(m29348c = "kotlinx.coroutines.channels.BufferedChannel", m29349f = "BufferedChannel.kt", m29350i = {}, m29351l = {739}, m29352m = "receiveCatching-JP2dKIU$suspendImpl", m29353n = {}, m29354s = {})
/* loaded from: classes4.dex */
final class BufferedChannel$receiveCatching$1<E> extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatching$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatching$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object m33706receiveCatchingJP2dKIU$suspendImpl = BufferedChannel.m33706receiveCatchingJP2dKIU$suspendImpl(this.this$0, this);
        return m33706receiveCatchingJP2dKIU$suspendImpl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? m33706receiveCatchingJP2dKIU$suspendImpl : ChannelResult.m33714boximpl(m33706receiveCatchingJP2dKIU$suspendImpl);
    }
}
