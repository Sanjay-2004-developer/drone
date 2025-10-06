package com.cooingdv.rcufo.tools;

import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public class TimeFormater {
    public static final SimpleDateFormat yyyyMMdd = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    public static final SimpleDateFormat yyyyMMddHHmm = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
    public static final SimpleDateFormat yyyyMMddHHmmss = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    public static final SimpleDateFormat yyyyMMdd_HHmmss = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());

    public enum DateType {
        YEAR,
        MONTH,
        DAY,
        HOUR,
        MIN,
        SEC,
        TIME
    }

    public static String formatYMD(long j2) {
        return formatYMD(new Date(j2));
    }

    public static String formatYMD(Date date) {
        return yyyyMMdd.format(date);
    }

    public static String formatYMD(Calendar calendar) {
        return formatYMD(calendar.getTime());
    }

    public static String formatYMDHM(long j2) {
        return formatYMDHM(new Date(j2));
    }

    public static String formatYMDHM(Date date) {
        return yyyyMMddHHmm.format(date);
    }

    public static String formatYMDHM(Calendar calendar) {
        return formatYMDHM(calendar.getTime());
    }

    public static String formatYMDHMS(long j2) {
        return formatYMDHMS(new Date(j2));
    }

    public static String formatYMDHMS(Date date) {
        return yyyyMMddHHmmss.format(date);
    }

    public static String formatYMD_HMS(long j2) {
        return formatYMD_HMS(new Date(j2));
    }

    public static String formatYMD_HMS(Date date) {
        return yyyyMMdd_HHmmss.format(date);
    }

    public static String formatYMDHMS(Calendar calendar) {
        return formatYMDHMS(calendar.getTime());
    }

    public static String getTimeFormatValue(int i2) {
        int i3 = i2 / 60;
        int i4 = (i3 / 60) % 24;
        int i5 = i3 % 60;
        int i6 = i2 % 60;
        return i4 == 0 ? MessageFormat.format("{0,number,00}:{1,number,00}", Integer.valueOf(i5), Integer.valueOf(i6)) : MessageFormat.format("{0,number,00}:{1,number,00}:{2,number,00}", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static String getHHMMSSFormatValue(int i2) {
        long j2 = i2 / 1000;
        long j3 = j2 / 60;
        return MessageFormat.format("{0,number,00}:{1,number,00}:{2,number,00}", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60), Long.valueOf(j2 % 60));
    }

    public static String getFormatedDateString(int i2) {
        TimeZone simpleTimeZone;
        if (i2 > 13 || i2 < -12) {
            i2 = 0;
        }
        int i3 = i2 * 60 * 60 * 1000;
        String[] availableIDs = TimeZone.getAvailableIDs(i3);
        if (availableIDs.length == 0) {
            simpleTimeZone = TimeZone.getDefault();
        } else {
            simpleTimeZone = new SimpleTimeZone(i3, availableIDs[0]);
        }
        SimpleDateFormat simpleDateFormat = yyyyMMddHHmmss;
        simpleDateFormat.setTimeZone(simpleTimeZone);
        return simpleDateFormat.format(new Date());
    }

    public static String getDateTime(String str, SimpleDateFormat simpleDateFormat, DateType dateType) {
        Date date;
        if (str == null || str.isEmpty() || simpleDateFormat == null) {
            return null;
        }
        try {
            date = simpleDateFormat.parse(str);
        } catch (ParseException e2) {
            e2.printStackTrace();
            date = null;
        }
        if (date == null) {
            return null;
        }
        switch (C32741.$SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[dateType.ordinal()]) {
            case 1:
                return String.valueOf(date.getYear() + 1900);
            case 2:
                return String.valueOf(date.getMonth() + 1);
            case 3:
                return String.valueOf(date.getDate());
            case 4:
                return String.valueOf(date.getHours());
            case 5:
                return String.valueOf(date.getMinutes());
            case 6:
                return String.valueOf(date.getSeconds());
            case 7:
                return getInt2TwoByte(date.getHours()) + ":" + getInt2TwoByte(date.getMinutes()) + ":" + getInt2TwoByte(date.getSeconds());
            default:
                return null;
        }
    }

    /* renamed from: com.cooingdv.rcufo.tools.TimeFormater$1 */
    static /* synthetic */ class C32741 {
        static final /* synthetic */ int[] $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType;

        static {
            int[] iArr = new int[DateType.values().length];
            $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType = iArr;
            try {
                iArr[DateType.YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[DateType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[DateType.DAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[DateType.HOUR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[DateType.MIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[DateType.SEC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$cooingdv$rcufo$tools$TimeFormater$DateType[DateType.TIME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static String getFormatedDateTime(SimpleDateFormat simpleDateFormat, long j2) {
        if (simpleDateFormat == null || j2 < 0) {
            return null;
        }
        return simpleDateFormat.format(new Date(j2));
    }

    private static String getInt2TwoByte(int i2) {
        String valueOf = String.valueOf(i2);
        if (i2 >= 10) {
            return valueOf;
        }
        return "0" + i2;
    }

    public static String showRecordingTimeFormat(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        return String.format(Locale.getDefault(), "%02d : %02d", Integer.valueOf((i2 / 60) % 60), Integer.valueOf(i2 % 60));
    }

    public static String showDurationFormat(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = i2 / 1000;
        return String.format(Locale.getDefault(), "%02d : %02d", Integer.valueOf(i3 / 60), Integer.valueOf(i3 % 60));
    }
}
