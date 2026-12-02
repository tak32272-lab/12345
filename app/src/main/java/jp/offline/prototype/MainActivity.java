package jp.offline.prototype;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;
import android.graphics.RectF;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        setContentView(new FieldView());
    }

    final class FieldView extends View {
        final Paint p = new Paint(3);
        float x = 0.5f, y = 0.58f;
        FieldView() { super(MainActivity.this); setBackgroundColor(Color.rgb(95,155,83)); }
        void fill(Canvas c, int color, float l,float t,float r,float b) {
            p.setColor(color); c.drawRect(l,t,r,b,p);
        }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth(), h=getHeight();
            fill(c, Color.rgb(105,165,91),0,0,w,h);
            p.setColor(Color.rgb(183,154,105));
            c.drawRoundRect(new RectF(0,h*.39f,w,h*.69f),h*.12f,h*.12f,p);
            p.setColor(Color.rgb(205,180,130));
            c.drawRoundRect(new RectF(0,h*.45f,w,h*.62f),h*.08f,h*.08f,p);
            for(int i=0;i<7;i++) {
                float tx=w*(.08f+i*.14f), ty=h*(i%2==0?.20f:.82f);
                p.setColor(Color.rgb(105,72,43)); c.drawRect(tx-5,ty,tx+5,ty+25,p);
                p.setColor(Color.rgb(34,105,55)); c.drawCircle(tx,ty-8,23,p);
                p.setColor(Color.rgb(53,132,65)); c.drawCircle(tx-9,ty-14,13,p);
            }
            p.setColor(0x44000000); c.drawOval(x*w-18,y*h+13,x*w+18,y*h+22,p);
            p.setColor(Color.rgb(45,75,155)); c.drawRoundRect(x*w-13,y*h-2,x*w+13,y*h+30,7,7,p);
            p.setColor(Color.rgb(242,196,151)); c.drawCircle(x*w,y*h-13,12,p);
            p.setColor(Color.rgb(75,48,30)); c.drawArc(x*w-12,y*h-25,x*w+12,y*h-4,180,180,false,p);
            p.setColor(Color.WHITE); p.setTextSize(18);
            c.drawText("OFFLINE WALK  •  画面をタッチして移動",24,32,p);
        }
        @Override public boolean onTouchEvent(MotionEvent e) {
            float w=Math.max(1,getWidth()), h=Math.max(1,getHeight());
            if(e.getAction()==MotionEvent.ACTION_DOWN || e.getAction()==MotionEvent.ACTION_MOVE) {
                x=Math.max(.04f,Math.min(.96f,e.getX()/w));
                y=Math.max(.12f,Math.min(.90f,e.getY()/h));
                invalidate(); return true;
            }
            return true;
        }
    }
}
