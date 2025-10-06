package kotlinx.coroutines.sync;

import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;

/* compiled from: Mutex.kt */
@Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = Opcodes.ARETURN)
@DebugMetadata(m29348c = "kotlinx.coroutines.sync.MutexKt", m29349f = "Mutex.kt", m29350i = {0, 0, 0}, m29351l = {125}, m29352m = "withLock", m29353n = {"$this$withLock", "owner", C7198a.h.f17597h}, m29354s = {"L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
final class MutexKt$withLock$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    MutexKt$withLock$1(Continuation<? super MutexKt$withLock$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return MutexKt.withLock(null, null, null, this);
    }
}
