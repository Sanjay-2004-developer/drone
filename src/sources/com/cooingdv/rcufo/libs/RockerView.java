package com.cooingdv.rcufo.libs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.cooingdv.rcufo.C3197R;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class RockerView extends View {
    private static final double ANGLE_0 = 0.0d;
    private static final double ANGLE_360 = 360.0d;
    private static final double ANGLE_4D_OF_0P = 0.0d;
    private static final double ANGLE_4D_OF_1P = 90.0d;
    private static final double ANGLE_4D_OF_2P = 180.0d;
    private static final double ANGLE_4D_OF_3P = 270.0d;
    private static final double ANGLE_8D_OF_0P = 22.5d;
    private static final double ANGLE_8D_OF_1P = 67.5d;
    private static final double ANGLE_8D_OF_2P = 112.5d;
    private static final double ANGLE_8D_OF_3P = 157.5d;
    private static final double ANGLE_8D_OF_4P = 202.5d;
    private static final double ANGLE_8D_OF_5P = 247.5d;
    private static final double ANGLE_8D_OF_6P = 292.5d;
    private static final double ANGLE_8D_OF_7P = 337.5d;
    private static final double ANGLE_HORIZONTAL_2D_OF_0P = 90.0d;
    private static final double ANGLE_HORIZONTAL_2D_OF_1P = 270.0d;
    private static final double ANGLE_ROTATE45_4D_OF_0P = 45.0d;
    private static final double ANGLE_ROTATE45_4D_OF_1P = 135.0d;
    private static final double ANGLE_ROTATE45_4D_OF_2P = 225.0d;
    private static final double ANGLE_ROTATE45_4D_OF_3P = 315.0d;
    private static final double ANGLE_VERTICAL_2D_OF_0P = 0.0d;
    private static final double ANGLE_VERTICAL_2D_OF_1P = 180.0d;
    private static final int AREA_BACKGROUND_MODE_COLOR = 1;
    private static final int AREA_BACKGROUND_MODE_DEFAULT = 3;
    private static final int AREA_BACKGROUND_MODE_PIC = 0;
    private static final int AREA_BACKGROUND_MODE_XML = 2;
    private static final float DEFAULT_ROCKER_SCALE = 0.5f;
    private static final int DEFAULT_SIZE = 500;
    private static final int MAX_OFFSET = 255;
    private static final int ROCKER_BACKGROUND_MODE_COLOR = 5;
    private static final int ROCKER_BACKGROUND_MODE_DEFAULT = 7;
    private static final int ROCKER_BACKGROUND_MODE_PIC = 4;
    private static final int ROCKER_BACKGROUND_MODE_XML = 6;
    private static final String TAG = "RockerView";
    private float baseDistance;

    /* renamed from: cx */
    public int f13306cx;

    /* renamed from: cy */
    public int f13307cy;
    private int distance;
    Rect dst;
    private boolean isFixHeight;
    private boolean isJohnCustomMode;
    private boolean isJohnGravityMode;
    public int isTounching;
    private float lastDistance;
    private int mAreaBackgroundMode;
    private Paint mAreaBackgroundPaint;
    private Bitmap mAreaBitmap;
    private int mAreaColor;
    private int mAreaRadius;
    private CallBackMode mCallBackMode;
    private Point mCenterPoint;
    private DirectionMode mDirectionMode;
    private int mDistanceLevel;
    private OnAngleChangeListener mOnAngleChangeListener;
    private OnDistanceLevelListener mOnDistanceLevelListener;
    private OnShakeListener mOnShakeListener;
    private float mPeerOffset;
    private int mRockerBackgroundMode;
    private Bitmap mRockerBitmap;
    private int mRockerColor;
    private Paint mRockerPaint;
    private Point mRockerPosition;
    private int mRockerRadius;
    private float mRockerScale;
    private Timer mTimer;
    private int sendFlag;
    Rect src;
    private Direction tempDirection;

    public enum CallBackMode {
        CALL_BACK_MODE_MOVE,
        CALL_BACK_MODE_STATE_CHANGE,
        CALL_BACK_MODE_STATE_DISTANCE_CHANGE
    }

    public enum Direction {
        DIRECTION_LEFT,
        DIRECTION_RIGHT,
        DIRECTION_UP,
        DIRECTION_DOWN,
        DIRECTION_UP_LEFT,
        DIRECTION_UP_RIGHT,
        DIRECTION_DOWN_LEFT,
        DIRECTION_DOWN_RIGHT,
        DIRECTION_CENTER
    }

    public enum DirectionMode {
        DIRECTION_2_HORIZONTAL,
        DIRECTION_2_VERTICAL,
        DIRECTION_4_ROTATE_0,
        DIRECTION_4_ROTATE_45,
        DIRECTION_8
    }

    public interface OnAngleChangeListener {
        void angle(RockerView rockerView, double d2);

        void onFinish();

        void onStart();
    }

    public interface OnDistanceLevelListener {
        void onDistanceLevel(int i2);
    }

    public interface OnShakeListener {
        void direction(RockerView rockerView, Direction direction, double d2, int i2, int i3);

        void onFinish(RockerView rockerView);

        void onMove(RockerView rockerView, float f2, float f3, int i2);

        void onShakeStart(RockerView rockerView);
    }

    public Point getmRockerPosition() {
        return this.mRockerPosition;
    }

    public void setmRockerPosition(Point point) {
        this.mRockerPosition = point;
    }

    public int getmAreaRadius() {
        return this.mAreaRadius;
    }

    public RockerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCallBackMode = CallBackMode.CALL_BACK_MODE_MOVE;
        this.tempDirection = Direction.DIRECTION_CENTER;
        this.lastDistance = 0.0f;
        this.isFixHeight = false;
        this.baseDistance = 0.0f;
        this.mDistanceLevel = 10;
        this.mAreaBackgroundMode = 3;
        this.mRockerBackgroundMode = 7;
        this.isJohnCustomMode = false;
        this.isJohnGravityMode = false;
        this.sendFlag = 0;
        this.isTounching = 0;
        this.mTimer = new Timer();
        this.src = new Rect();
        this.dst = new Rect();
        initAttribute(context, attributeSet);
        isInEditMode();
        Paint paint = new Paint();
        this.mAreaBackgroundPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mRockerPaint = paint2;
        paint2.setAntiAlias(true);
        this.mCenterPoint = new Point();
        this.mRockerPosition = new Point();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private void initAttribute(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3197R.styleable.RockerView);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            if (drawable instanceof BitmapDrawable) {
                this.mAreaBitmap = ((BitmapDrawable) drawable).getBitmap();
                this.mAreaBackgroundMode = 0;
            } else if (drawable instanceof GradientDrawable) {
                this.mAreaBitmap = drawable2Bitmap(drawable);
                this.mAreaBackgroundMode = 2;
            } else if (drawable instanceof ColorDrawable) {
                this.mAreaColor = ((ColorDrawable) drawable).getColor();
                this.mAreaBackgroundMode = 1;
            } else {
                this.mAreaBackgroundMode = 3;
            }
        } else {
            this.mAreaBackgroundMode = 3;
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(1);
        if (drawable2 != null) {
            if (drawable2 instanceof BitmapDrawable) {
                this.mRockerBitmap = ((BitmapDrawable) drawable2).getBitmap();
                this.mRockerBackgroundMode = 4;
            } else if (drawable2 instanceof GradientDrawable) {
                this.mRockerBitmap = drawable2Bitmap(drawable2);
                this.mRockerBackgroundMode = 6;
            } else if (drawable2 instanceof ColorDrawable) {
                this.mRockerColor = ((ColorDrawable) drawable2).getColor();
                this.mRockerBackgroundMode = 5;
            } else {
                this.mRockerBackgroundMode = 7;
            }
        } else {
            this.mRockerBackgroundMode = 7;
        }
        this.mRockerScale = obtainStyledAttributes.getFloat(3, DEFAULT_ROCKER_SCALE);
        this.mDistanceLevel = obtainStyledAttributes.getInt(4, 10);
        this.mCallBackMode = getCallBackMode(obtainStyledAttributes.getInt(2, 0));
        this.mPeerOffset = 25.5f;
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        if (mode != 1073741824) {
            size = 500;
        }
        if (mode2 != 1073741824) {
            size2 = 500;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i2 = measuredWidth / 2;
        this.f13306cx = i2;
        int i3 = measuredHeight / 2;
        this.f13307cy = i3;
        this.mCenterPoint.set(i2, i3);
        int i4 = (int) ((measuredWidth <= measuredHeight ? this.f13306cx : this.f13307cy) / (this.mRockerScale + 1.0f));
        this.mAreaRadius = i4;
        this.mRockerRadius = (int) (i4 * this.mRockerScale);
        if (this.mRockerPosition.x == 0 || this.mRockerPosition.y == 0) {
            if (this.isFixHeight) {
                this.mRockerPosition.set(this.mCenterPoint.x, this.mCenterPoint.y);
            } else {
                this.mRockerPosition.set(this.mCenterPoint.x, measuredHeight - this.mRockerRadius);
            }
        }
        int i5 = this.mAreaBackgroundMode;
        if (i5 == 0 || 2 == i5) {
            this.src.set(0, 0, this.mAreaBitmap.getWidth(), this.mAreaBitmap.getHeight());
            this.dst.set(this.mCenterPoint.x - this.mAreaRadius, this.mCenterPoint.y - this.mAreaRadius, this.mCenterPoint.x + this.mAreaRadius, this.mCenterPoint.y + this.mAreaRadius);
            canvas.drawBitmap(this.mAreaBitmap, this.src, this.dst, this.mAreaBackgroundPaint);
        } else if (1 == i5) {
            this.mAreaBackgroundPaint.setColor(this.mAreaColor);
            canvas.drawCircle(this.mCenterPoint.x, this.mCenterPoint.y, this.mAreaRadius, this.mAreaBackgroundPaint);
        } else {
            this.mAreaBackgroundPaint.setColor(-7829368);
            canvas.drawCircle(this.mCenterPoint.x, this.mCenterPoint.y, this.mAreaRadius, this.mAreaBackgroundPaint);
        }
        int i6 = this.mRockerBackgroundMode;
        if (4 == i6 || 6 == i6) {
            this.src.set(0, 0, this.mRockerBitmap.getWidth(), this.mRockerBitmap.getHeight());
            this.dst.set(this.mRockerPosition.x - this.mRockerRadius, this.mRockerPosition.y - this.mRockerRadius, this.mRockerPosition.x + this.mRockerRadius, this.mRockerPosition.y + this.mRockerRadius);
            canvas.drawBitmap(this.mRockerBitmap, this.src, this.dst, this.mRockerPaint);
        } else if (5 == i6) {
            this.mRockerPaint.setColor(this.mRockerColor);
            canvas.drawCircle(this.mRockerPosition.x, this.mRockerPosition.y, this.mRockerRadius, this.mRockerPaint);
        } else {
            this.mRockerPaint.setColor(-65536);
            canvas.drawCircle(this.mRockerPosition.x, this.mRockerPosition.y, this.mRockerRadius, this.mRockerPaint);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L32;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.libs.RockerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setPosition(int i2, int i3) {
        int i4 = (this.mAreaRadius + this.mRockerRadius) * 2;
        Point point = this.mCenterPoint;
        Point point2 = new Point((i2 * i4) / 100, (i4 * i3) / 100);
        int i5 = this.mAreaRadius;
        this.mRockerPosition = getRockerPositionPoint(point, point2, i5 + r5, this.mRockerRadius);
        moveRocker(r4.x, this.mRockerPosition.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Point getRockerPositionPoint(Point point, Point point2, float f2, float f3) {
        float f4 = point2.x - point.x;
        float f5 = point2.y - point.y;
        float sqrt = (float) Math.sqrt((f4 * f4) + (f5 * f5));
        double acos = Math.acos(f4 / sqrt) * (point2.y < point.y ? -1 : 1);
        double radian2Angle = radian2Angle(acos);
        int i2 = point2.x - point.x;
        int i3 = point.y - point2.y;
        float f6 = -f2;
        if (i2 < f6) {
            i2 = (int) f6;
        }
        if (i2 > f2) {
            i2 = (int) f2;
        }
        int i4 = i2;
        if (i3 < f6) {
            i3 = (int) f6;
        }
        int i5 = ((float) i3) > f2 ? (int) f2 : i3;
        float f7 = sqrt + f3;
        if (f7 <= f2) {
            if (!this.isFixHeight) {
                callBack(radian2Angle, (int) sqrt, point2.y, i4, i5);
            } else if (f7 >= (f2 * 2.0f) / 5.0f) {
                callBack(radian2Angle, (int) sqrt, point2.y, i4, i5);
            }
            return point2;
        }
        double d2 = f2 - f3;
        int cos = (int) (point.x + (Math.cos(acos) * d2));
        int sin = (int) (point.y + (d2 * Math.sin(acos)));
        callBack(radian2Angle, (int) Math.sqrt(((cos - point.x) * (cos - point.x)) + ((sin - point.y) * (sin - point.y))), sin, i4, i5);
        return new Point(cos, sin);
    }

    public void moveRocker(float f2, float f3) {
        this.sendFlag = 0;
        this.mRockerPosition.set((int) f2, (int) f3);
        invalidate();
    }

    private double radian2Angle(double d2) {
        double round = Math.round((d2 / 3.141592653589793d) * 180.0d);
        return round >= 0.0d ? round : round + ANGLE_360;
    }

    private Bitmap drawable2Bitmap(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }

    private void callBackStart() {
        this.tempDirection = Direction.DIRECTION_CENTER;
        OnAngleChangeListener onAngleChangeListener = this.mOnAngleChangeListener;
        if (onAngleChangeListener != null) {
            onAngleChangeListener.onStart();
        }
        OnShakeListener onShakeListener = this.mOnShakeListener;
        if (onShakeListener != null) {
            onShakeListener.onShakeStart(this);
        }
    }

    private void callBack(double d2, int i2, int i3, int i4, int i5) {
        float f2 = i2;
        float abs = Math.abs(f2 - this.lastDistance);
        float f3 = this.baseDistance;
        int i6 = this.mDistanceLevel;
        if (abs >= f3 / i6) {
            this.lastDistance = f2;
            OnDistanceLevelListener onDistanceLevelListener = this.mOnDistanceLevelListener;
            if (onDistanceLevelListener != null) {
                onDistanceLevelListener.onDistanceLevel((int) (f2 / (f3 / i6)));
            }
        }
        OnAngleChangeListener onAngleChangeListener = this.mOnAngleChangeListener;
        if (onAngleChangeListener != null) {
            onAngleChangeListener.angle(this, d2);
        }
        int offset = getOffset(i3);
        OnShakeListener onShakeListener = this.mOnShakeListener;
        if (onShakeListener != null) {
            onShakeListener.onMove(this, i4, i5, this.mAreaRadius + this.mRockerRadius);
            if (CallBackMode.CALL_BACK_MODE_MOVE == this.mCallBackMode) {
                int i7 = C32452.$SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[this.mDirectionMode.ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 != 4) {
                                if (i7 == 5) {
                                    if ((0.0d <= d2 && ANGLE_8D_OF_0P > d2) || (ANGLE_8D_OF_7P <= d2 && ANGLE_360 > d2)) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_0P <= d2 && ANGLE_8D_OF_1P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_RIGHT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_1P <= d2 && ANGLE_8D_OF_2P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_2P <= d2 && ANGLE_8D_OF_3P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_3P <= d2 && ANGLE_8D_OF_4P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_4P <= d2 && ANGLE_8D_OF_5P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_5P <= d2 && ANGLE_8D_OF_6P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_6P <= d2 && ANGLE_8D_OF_7P > d2) {
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_RIGHT, d2, 0, i2);
                                    }
                                }
                            } else if ((0.0d <= d2 && ANGLE_ROTATE45_4D_OF_0P > d2) || (ANGLE_ROTATE45_4D_OF_3P <= d2 && ANGLE_360 > d2)) {
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_0P <= d2 && ANGLE_ROTATE45_4D_OF_1P > d2) {
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_1P <= d2 && ANGLE_ROTATE45_4D_OF_2P > d2) {
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_2P <= d2 && ANGLE_ROTATE45_4D_OF_3P > d2) {
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, 0, i2);
                            }
                        } else if (0.0d <= d2 && 90.0d > d2) {
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_RIGHT, d2, 0, i2);
                        } else if (90.0d <= d2 && 180.0d > d2) {
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_LEFT, d2, 0, i2);
                        } else if (180.0d <= d2 && 270.0d > d2) {
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_LEFT, d2, 0, i2);
                        } else if (270.0d <= d2 && ANGLE_360 > d2) {
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_RIGHT, d2, 0, i2);
                        }
                    } else if (0.0d <= d2 && 180.0d > d2) {
                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, offset, i2);
                    } else if (180.0d <= d2 && ANGLE_360 > d2) {
                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, offset, i2);
                    }
                } else if ((0.0d <= d2 && 90.0d > d2) || (270.0d <= d2 && ANGLE_360 > d2)) {
                    this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                } else if (90.0d <= d2 && 270.0d > d2) {
                    this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                }
            } else if (CallBackMode.CALL_BACK_MODE_STATE_CHANGE == this.mCallBackMode) {
                int i8 = C32452.$SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[this.mDirectionMode.ordinal()];
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                if (i8 == 5) {
                                    if (((0.0d <= d2 && ANGLE_8D_OF_0P > d2) || (ANGLE_8D_OF_7P <= d2 && ANGLE_360 > d2)) && this.tempDirection != Direction.DIRECTION_RIGHT) {
                                        this.tempDirection = Direction.DIRECTION_RIGHT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_0P <= d2 && ANGLE_8D_OF_1P > d2 && this.tempDirection != Direction.DIRECTION_DOWN_RIGHT) {
                                        this.tempDirection = Direction.DIRECTION_DOWN_RIGHT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_RIGHT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_1P <= d2 && ANGLE_8D_OF_2P > d2 && this.tempDirection != Direction.DIRECTION_DOWN) {
                                        this.tempDirection = Direction.DIRECTION_DOWN;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_2P <= d2 && ANGLE_8D_OF_3P > d2 && this.tempDirection != Direction.DIRECTION_DOWN_LEFT) {
                                        this.tempDirection = Direction.DIRECTION_DOWN_LEFT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_3P <= d2 && ANGLE_8D_OF_4P > d2 && this.tempDirection != Direction.DIRECTION_LEFT) {
                                        this.tempDirection = Direction.DIRECTION_LEFT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_4P <= d2 && ANGLE_8D_OF_5P > d2 && this.tempDirection != Direction.DIRECTION_UP_LEFT) {
                                        this.tempDirection = Direction.DIRECTION_UP_LEFT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_5P <= d2 && ANGLE_8D_OF_6P > d2 && this.tempDirection != Direction.DIRECTION_UP) {
                                        this.tempDirection = Direction.DIRECTION_UP;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_6P <= d2 && ANGLE_8D_OF_7P > d2 && this.tempDirection != Direction.DIRECTION_UP_RIGHT) {
                                        this.tempDirection = Direction.DIRECTION_UP_RIGHT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_RIGHT, d2, 0, i2);
                                    }
                                }
                            } else if (((0.0d <= d2 && ANGLE_ROTATE45_4D_OF_0P > d2) || (ANGLE_ROTATE45_4D_OF_3P <= d2 && ANGLE_360 > d2)) && this.tempDirection != Direction.DIRECTION_RIGHT) {
                                this.tempDirection = Direction.DIRECTION_RIGHT;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_0P <= d2 && ANGLE_ROTATE45_4D_OF_1P > d2 && this.tempDirection != Direction.DIRECTION_DOWN) {
                                this.tempDirection = Direction.DIRECTION_DOWN;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_1P <= d2 && ANGLE_ROTATE45_4D_OF_2P > d2 && this.tempDirection != Direction.DIRECTION_LEFT) {
                                this.tempDirection = Direction.DIRECTION_LEFT;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_2P <= d2 && ANGLE_ROTATE45_4D_OF_3P > d2 && this.tempDirection != Direction.DIRECTION_UP) {
                                this.tempDirection = Direction.DIRECTION_UP;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, 0, i2);
                            }
                        } else if (0.0d <= d2 && 90.0d > d2 && this.tempDirection != Direction.DIRECTION_DOWN_RIGHT) {
                            this.tempDirection = Direction.DIRECTION_DOWN_RIGHT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_RIGHT, d2, 0, i2);
                        } else if (90.0d <= d2 && 180.0d > d2 && this.tempDirection != Direction.DIRECTION_DOWN_LEFT) {
                            this.tempDirection = Direction.DIRECTION_DOWN_LEFT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_LEFT, d2, 0, i2);
                        } else if (180.0d <= d2 && 270.0d > d2 && this.tempDirection != Direction.DIRECTION_UP_LEFT) {
                            this.tempDirection = Direction.DIRECTION_UP_LEFT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_LEFT, d2, 0, i2);
                        } else if (270.0d <= d2 && ANGLE_360 > d2 && this.tempDirection != Direction.DIRECTION_UP_RIGHT) {
                            this.tempDirection = Direction.DIRECTION_UP_RIGHT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_RIGHT, d2, 0, i2);
                        }
                    } else if (0.0d <= d2 && 180.0d > d2 && this.tempDirection != Direction.DIRECTION_DOWN) {
                        this.tempDirection = Direction.DIRECTION_DOWN;
                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, offset, i2);
                    } else if (180.0d <= d2 && ANGLE_360 > d2 && this.tempDirection != Direction.DIRECTION_UP) {
                        this.tempDirection = Direction.DIRECTION_UP;
                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, offset, i2);
                    }
                } else if (((0.0d <= d2 && 90.0d > d2) || (270.0d <= d2 && ANGLE_360 > d2)) && this.tempDirection != Direction.DIRECTION_RIGHT) {
                    this.tempDirection = Direction.DIRECTION_RIGHT;
                    this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                } else if (90.0d <= d2 && 270.0d > d2 && this.tempDirection != Direction.DIRECTION_LEFT) {
                    this.tempDirection = Direction.DIRECTION_LEFT;
                    this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                }
            } else if (CallBackMode.CALL_BACK_MODE_STATE_DISTANCE_CHANGE == this.mCallBackMode) {
                int i9 = C32452.$SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[this.mDirectionMode.ordinal()];
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 != 4) {
                                if (i9 == 5) {
                                    if (((0.0d <= d2 && ANGLE_8D_OF_0P > d2) || (ANGLE_8D_OF_7P <= d2 && ANGLE_360 > d2)) && (this.tempDirection != Direction.DIRECTION_RIGHT || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_RIGHT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_0P <= d2 && ANGLE_8D_OF_1P > d2 && (this.tempDirection != Direction.DIRECTION_DOWN_RIGHT || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_DOWN_RIGHT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_RIGHT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_1P <= d2 && ANGLE_8D_OF_2P > d2 && (this.tempDirection != Direction.DIRECTION_DOWN || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_DOWN;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_2P <= d2 && ANGLE_8D_OF_3P > d2 && (this.tempDirection != Direction.DIRECTION_DOWN_LEFT || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_DOWN_LEFT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_3P <= d2 && ANGLE_8D_OF_4P > d2 && (this.tempDirection != Direction.DIRECTION_LEFT || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_LEFT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_4P <= d2 && ANGLE_8D_OF_5P > d2 && (this.tempDirection != Direction.DIRECTION_UP_LEFT || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_UP_LEFT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_LEFT, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_5P <= d2 && ANGLE_8D_OF_6P > d2 && (this.tempDirection != Direction.DIRECTION_UP || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_UP;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, 0, i2);
                                    } else if (ANGLE_8D_OF_6P <= d2 && ANGLE_8D_OF_7P > d2 && (this.tempDirection != Direction.DIRECTION_UP_RIGHT || i2 != this.distance)) {
                                        this.tempDirection = Direction.DIRECTION_UP_RIGHT;
                                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_RIGHT, d2, 0, i2);
                                    }
                                }
                            } else if (((0.0d <= d2 && ANGLE_ROTATE45_4D_OF_0P > d2) || (ANGLE_ROTATE45_4D_OF_3P <= d2 && ANGLE_360 > d2)) && (this.tempDirection != Direction.DIRECTION_RIGHT || i2 != this.distance)) {
                                this.tempDirection = Direction.DIRECTION_RIGHT;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_0P <= d2 && ANGLE_ROTATE45_4D_OF_1P > d2 && (this.tempDirection != Direction.DIRECTION_DOWN || i2 != this.distance)) {
                                this.tempDirection = Direction.DIRECTION_DOWN;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_1P <= d2 && ANGLE_ROTATE45_4D_OF_2P > d2 && (this.tempDirection != Direction.DIRECTION_LEFT || i2 != this.distance)) {
                                this.tempDirection = Direction.DIRECTION_LEFT;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                            } else if (ANGLE_ROTATE45_4D_OF_2P <= d2 && ANGLE_ROTATE45_4D_OF_3P > d2 && (this.tempDirection != Direction.DIRECTION_UP || i2 != this.distance)) {
                                this.tempDirection = Direction.DIRECTION_UP;
                                this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, 0, i2);
                            }
                        } else if (0.0d <= d2 && 90.0d > d2 && (this.tempDirection != Direction.DIRECTION_DOWN_RIGHT || i2 != this.distance)) {
                            this.tempDirection = Direction.DIRECTION_DOWN_RIGHT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_RIGHT, d2, 0, i2);
                        } else if (90.0d <= d2 && 180.0d > d2 && (this.tempDirection != Direction.DIRECTION_DOWN_LEFT || i2 != this.distance)) {
                            this.tempDirection = Direction.DIRECTION_DOWN_LEFT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN_LEFT, d2, 0, i2);
                        } else if (180.0d <= d2 && 270.0d > d2 && (this.tempDirection != Direction.DIRECTION_UP_LEFT || i2 != this.distance)) {
                            this.tempDirection = Direction.DIRECTION_UP_LEFT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_LEFT, d2, 0, i2);
                        } else if (270.0d <= d2 && ANGLE_360 > d2 && (this.tempDirection != Direction.DIRECTION_UP_RIGHT || i2 != this.distance)) {
                            this.tempDirection = Direction.DIRECTION_UP_RIGHT;
                            this.mOnShakeListener.direction(this, Direction.DIRECTION_UP_RIGHT, d2, 0, i2);
                        }
                    } else if (0.0d <= d2 && 180.0d > d2 && (this.tempDirection != Direction.DIRECTION_DOWN || i2 != this.distance)) {
                        this.tempDirection = Direction.DIRECTION_DOWN;
                        this.mOnShakeListener.direction(this, Direction.DIRECTION_DOWN, d2, offset, i2);
                    } else if (180.0d <= d2 && ANGLE_360 > d2 && (this.tempDirection != Direction.DIRECTION_UP || i2 != this.distance)) {
                        this.tempDirection = Direction.DIRECTION_UP;
                        this.mOnShakeListener.direction(this, Direction.DIRECTION_UP, d2, offset, i2);
                    }
                } else if (((0.0d <= d2 && 90.0d > d2) || (270.0d <= d2 && ANGLE_360 > d2)) && (this.tempDirection != Direction.DIRECTION_RIGHT || i2 != this.distance)) {
                    this.tempDirection = Direction.DIRECTION_RIGHT;
                    this.mOnShakeListener.direction(this, Direction.DIRECTION_RIGHT, d2, 0, i2);
                } else if (90.0d <= d2 && 270.0d > d2 && (this.tempDirection != Direction.DIRECTION_LEFT || i2 != this.distance)) {
                    this.tempDirection = Direction.DIRECTION_LEFT;
                    this.mOnShakeListener.direction(this, Direction.DIRECTION_LEFT, d2, 0, i2);
                }
            }
            this.distance = i2;
        }
    }

    /* renamed from: com.cooingdv.rcufo.libs.RockerView$2 */
    static /* synthetic */ class C32452 {
        static final /* synthetic */ int[] $SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode;

        static {
            int[] iArr = new int[DirectionMode.values().length];
            $SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode = iArr;
            try {
                iArr[DirectionMode.DIRECTION_2_HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[DirectionMode.DIRECTION_2_VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[DirectionMode.DIRECTION_4_ROTATE_0.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[DirectionMode.DIRECTION_4_ROTATE_45.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$libs$RockerView$DirectionMode[DirectionMode.DIRECTION_8.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void setFixHeight(boolean z) {
        this.isFixHeight = z;
        if (z) {
            moveRocker(this.mCenterPoint.x, this.mCenterPoint.y);
        } else {
            moveRocker(this.mCenterPoint.x, Math.abs(getMeasuredHeight() - this.mRockerRadius));
        }
    }

    public void setIsJohnCustomMode(boolean z) {
        this.isJohnCustomMode = z;
    }

    public void setIsGravityMode(boolean z) {
        this.isJohnGravityMode = z;
    }

    public boolean getIsJohnCustomMode() {
        return this.isJohnCustomMode;
    }

    private void callBackFinish(RockerView rockerView) {
        this.tempDirection = Direction.DIRECTION_CENTER;
        OnAngleChangeListener onAngleChangeListener = this.mOnAngleChangeListener;
        if (onAngleChangeListener != null) {
            onAngleChangeListener.onFinish();
        }
        OnShakeListener onShakeListener = this.mOnShakeListener;
        if (onShakeListener != null) {
            onShakeListener.onFinish(rockerView);
        }
    }

    public int getRegionRadius() {
        return this.mAreaRadius;
    }

    public void setCallBackMode(CallBackMode callBackMode) {
        this.mCallBackMode = callBackMode;
    }

    private int getOffset(int i2) {
        int i3 = this.mRockerRadius + 5;
        int measuredHeight = (getMeasuredHeight() - this.mRockerRadius) - 5;
        int i4 = measuredHeight - i3;
        if (i2 <= i3) {
            return 255;
        }
        if (i2 >= measuredHeight) {
            return 0;
        }
        return (int) ((((measuredHeight - i2) * 10) / i4) * this.mPeerOffset);
    }

    public void setOnAngleChangeListener(OnAngleChangeListener onAngleChangeListener) {
        this.mOnAngleChangeListener = onAngleChangeListener;
    }

    public void setOnShakeListener(DirectionMode directionMode, OnShakeListener onShakeListener) {
        this.mDirectionMode = directionMode;
        this.mOnShakeListener = onShakeListener;
    }

    public void setOnDistanceLevelListener(OnDistanceLevelListener onDistanceLevelListener) {
        this.mOnDistanceLevelListener = onDistanceLevelListener;
    }

    private CallBackMode getCallBackMode(int i2) {
        if (i2 == 0) {
            return CallBackMode.CALL_BACK_MODE_MOVE;
        }
        if (i2 == 1) {
            return CallBackMode.CALL_BACK_MODE_STATE_CHANGE;
        }
        return this.mCallBackMode;
    }

    public void controlRise() {
        voiceControl(new Point(this.f13306cx, this.f13307cy - this.mAreaRadius), 500L, this.isFixHeight);
    }

    public void controlDrop() {
        voiceControl(new Point(this.f13306cx, this.f13307cy + this.mAreaRadius), 1000L, this.isFixHeight);
    }

    public void controlTurnLeft() {
        voiceControl(new Point(this.f13306cx - this.mAreaRadius, this.f13307cy), 500L, true);
    }

    public void controlTurnRight() {
        voiceControl(new Point(this.f13306cx + this.mAreaRadius, this.f13307cy), 500L, true);
    }

    public void controlForward() {
        voiceControl(new Point(this.f13306cx, this.f13307cy - this.mAreaRadius), 1500L, this.isFixHeight);
    }

    public void controlBackward() {
        voiceControl(new Point(this.f13306cx, this.f13307cy + this.mAreaRadius), 1500L, this.isFixHeight);
    }

    public void controlLeft() {
        voiceControl(new Point(this.f13306cx - this.mAreaRadius, this.f13307cy), 1500L, this.isFixHeight);
    }

    public void controlRight() {
        voiceControl(new Point(this.f13306cx + this.mAreaRadius, this.f13307cy), 1500L, this.isFixHeight);
    }

    private void voiceControl(Point point, long j2, boolean z) {
        Point point2 = this.mCenterPoint;
        int i2 = this.mAreaRadius;
        this.mRockerPosition = getRockerPositionPoint(point2, point, i2 + r2, this.mRockerRadius);
        moveRocker(r4.x, this.mRockerPosition.y);
        if (z) {
            this.mTimer.schedule(new TimerTask() { // from class: com.cooingdv.rcufo.libs.RockerView.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    RockerView rockerView = RockerView.this;
                    rockerView.mRockerPosition = rockerView.getRockerPositionPoint(rockerView.mCenterPoint, new Point(RockerView.this.f13306cx, RockerView.this.f13307cy), RockerView.this.mAreaRadius + RockerView.this.mRockerRadius, RockerView.this.mRockerRadius);
                    RockerView.this.moveRocker(r0.mRockerPosition.x, RockerView.this.mRockerPosition.y);
                    OnShakeListener onShakeListener = RockerView.this.mOnShakeListener;
                    RockerView rockerView2 = RockerView.this;
                    onShakeListener.onMove(rockerView2, 0.0f, 0.0f, rockerView2.mAreaRadius + RockerView.this.mRockerRadius);
                }
            }, j2);
        }
    }
}
