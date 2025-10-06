package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;

/* compiled from: Limit.kt */
@Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = Opcodes.ARETURN)
@DebugMetadata(m29348c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m29349f = "Limit.kt", m29350i = {0}, m29351l = {136}, m29352m = "collectWhile", m29353n = {"collector"}, m29354s = {"L$0"})
/* loaded from: classes4.dex */
final class FlowKt__LimitKt$collectWhile$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    FlowKt__LimitKt$collectWhile$1(Continuation<? super FlowKt__LimitKt$collectWhile$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return FlowKt__LimitKt.collectWhile(null, null, this);
    }
}
