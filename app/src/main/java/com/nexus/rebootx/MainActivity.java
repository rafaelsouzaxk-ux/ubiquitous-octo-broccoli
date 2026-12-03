package com.nexus.rebootx;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.net.*;
import android.view.*;
import android.widget.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(4, 14, 35);
    private final int PANEL = Color.rgb(8, 28, 61);
    private final int BLUE = Color.rgb(0, 183, 255);
    private final int LIME = Color.rgb(183, 255, 35);
    private final int WHITE = Color.rgb(245, 250, 255);
    private LinearLayout root, content, nav;
    private String current = "Início";
    private final ArrayList<AppItem> apps = new ArrayList<>();
    private static class AppItem {
        String label, pkg; Drawable icon;
        AppItem(String l, String p, Drawable i){label=l;pkg=p;icon=i;}
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(0);
        loadApps();
        buildShell();
        showPage("Início");
    }

    private void loadApps() {
        try {
            PackageManager pm = getPackageManager();
            Intent intent = new Intent(Intent.ACTION_MAIN, null);
            intent.addCategory(Intent.CATEGORY_LAUNCHER);
            List<ResolveInfo> list = pm.queryIntentActivities(intent, 0);
            Collections.sort(list, (a,b) -> a.loadLabel(pm).toString().compareToIgnoreCase(b.loadLabel(pm).toString()));
            for (ResolveInfo r : list) {
                String p = r.activityInfo.packageName;
                if (!p.equals(getPackageName())) apps.add(new AppItem(r.loadLabel(pm).toString(), p, r.loadIcon(pm)));
            }
        } catch (Exception ignored) {}
    }

    private void buildShell() {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        root.setPadding(dp(14), dp(8), dp(14), dp(8));
        setContentView(root);
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = text("NEXUS REBOOT", 21, WHITE, true);
        TextView x = text(" X", 25, LIME, true);
        LinearLayout logo = new LinearLayout(this); logo.setGravity(Gravity.CENTER_VERTICAL);
        logo.addView(brand); logo.addView(x);
        header.addView(logo, new LinearLayout.LayoutParams(0, -2, 1));
        TextView badge = text("POCKET MINI  •  BETA", 10, BLUE, true);
        header.addView(badge);
        root.addView(header, new LinearLayout.LayoutParams(-1, dp(48)));

        View line = new View(this); line.setBackgroundColor(BLUE);
        root.addView(line, new LinearLayout.LayoutParams(-1, dp(2)));

        content = new LinearLayout(this); content.setOrientation(LinearLayout.VERTICAL);
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        nav = new LinearLayout(this); nav.setGravity(Gravity.CENTER); nav.setPadding(0,dp(5),0,0);
        root.addView(nav, new LinearLayout.LayoutParams(-1, dp(58)));
        String[] pages = {"Início","Jogos","Apps","Temas","Sistema"};
        String[] icons = {"⌂","🎮","▦","◈","▥"};
        for (int i=0;i<pages.length;i++) {
            final String page = pages[i];
            LinearLayout item = new LinearLayout(this); item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER); item.setPadding(dp(2),dp(4),dp(2),dp(4));
            TextView ico = text(icons[i], 20, LIME, true);
            TextView label = text(page, 10, WHITE, false);
            item.addView(ico); item.addView(label);
            item.setOnClickListener(v -> showPage(page));
            nav.addView(item, new LinearLayout.LayoutParams(0,-1,1));
        }
    }

    private void showPage(String page) {
        current = page; content.removeAllViews();
        if (nav != null) {
            for(int i=0;i<nav.getChildCount();i++) {
                View v=nav.getChildAt(i);
                v.setBackground(round(i==Arrays.asList("Início","Jogos","Apps","Temas","Sistema").indexOf(page)?0x5533CFFF:0x00000000, 14, 0));
            }
        }
        if (page.equals("Início")) homePage();
        else if (page.equals("Jogos")) appPage(true);
        else if (page.equals("Apps")) appPage(false);
        else if (page.equals("Temas")) themesPage();
        else systemPage();
    }

    private void homePage() {
        FrameLayout hero = new FrameLayout(this);
        hero.setBackground(round(0xFF06152E, 22, BLUE));
        ImageView artwork = new ImageView(this);
        try {
            int artId = getResources().getIdentifier("nexus_concept", "drawable", getPackageName());
            if (artId != 0) {
                artwork.setImageResource(artId);
                artwork.setScaleType(ImageView.ScaleType.CENTER_CROP);
                hero.addView(artwork, new FrameLayout.LayoutParams(-1, -1));
            } else {
                hero.addView(new VoxelPanel(this), new FrameLayout.LayoutParams(-1, -1));
            }
        } catch (Exception ignored) {
            hero.addView(new VoxelPanel(this), new FrameLayout.LayoutParams(-1, -1));
        }
        View shade = new View(this);
        shade.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0xCC03132D, 0x2203132D, 0x0003132D}));
        hero.addView(shade, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout heroText = new LinearLayout(this);
        heroText.setOrientation(LinearLayout.VERTICAL);
        heroText.setGravity(Gravity.BOTTOM);
        heroText.setPadding(dp(14), dp(12), dp(12), dp(12));
        heroText.addView(text("REBOOT YOUR", 21, WHITE, true));
        heroText.addView(text("GAME UNIVERSE", 21, LIME, true));
        heroText.addView(text("PLAY  •  CUSTOMIZE  •  EVOLVE", 10, WHITE, true));
        hero.addView(heroText, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, dp(220)); hp.setMargins(0,dp(12),0,dp(12));
        content.addView(hero,hp);
        TextView welcome = text("SEU UNIVERSO GAMER, DO SEU JEITO", 17, WHITE, true);
        content.addView(welcome);
        content.addView(text("Um launcher experimental com visual cyber-cartoon, acesso rápido e personalização.", 12, 0xFFB8D3F5, false));
        LinearLayout quick = new LinearLayout(this); quick.setOrientation(LinearLayout.HORIZONTAL);
        String[][] tiles={{"🎮","Biblioteca","Jogos"},{"◈","Visual","Temas"},{"▥","Desempenho","Sistema"}};
        for(String[] t:tiles) {
            LinearLayout card = card();
            card.setOrientation(LinearLayout.VERTICAL); card.setGravity(Gravity.CENTER);
            card.addView(text(t[0],24,LIME,true)); card.addView(text(t[1],12,WHITE,true));
            card.setOnClickListener(v -> showPage(t[2]));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0,dp(90),1); p.setMargins(dp(3),dp(12),dp(3),dp(8)); quick.addView(card,p);
        }
        content.addView(quick);
        content.addView(section("ABRIR RECENTEMENTE"));
        int shown=0;
        for(AppItem a:apps) { if(shown++>=4) break; content.addView(appRow(a)); }
        if(apps.isEmpty()) content.addView(text("Nenhum aplicativo encontrado. Abra a página Apps para atualizar a lista.",12,0xFFB8D3F5,false));
    }

    private void appPage(boolean games) {
        content.addView(section(games ? "BIBLIOTECA DE JOGOS" : "TODOS OS APLICATIVOS"));
        EditText search = new EditText(this);
        search.setSingleLine(true); search.setHint(games?"Buscar jogos...":"Buscar aplicativos...");
        search.setHintTextColor(0xFF8EA8CA); search.setTextColor(WHITE); search.setPadding(dp(14),0,dp(14),0);
        search.setBackground(round(PANEL,18,BLUE));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,dp(46)); sp.setMargins(0,dp(8),0,dp(12)); content.addView(search,sp);
        LinearLayout list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); content.addView(list);
        Runnable populate = () -> {
            list.removeAllViews();
            String q=search.getText().toString().toLowerCase(Locale.ROOT); int n=0;
            for(AppItem a:apps) {
                if(!a.label.toLowerCase(Locale.ROOT).contains(q)) continue;
                if(games && !looksLikeGame(a.label)) continue;
                list.addView(appRow(a)); n++;
            }
            if(n==0) list.addView(text(games?"Nenhum jogo detectado pelo nome. Use Apps para abrir qualquer aplicativo.":"Nenhum resultado.",12,0xFFB8D3F5,false));
        };
        search.addTextChangedListener(new android.text.TextWatcher(){
            public void beforeTextChanged(CharSequence s,int st,int c,int aft){}
            public void onTextChanged(CharSequence s,int st,int before,int count){populate.run();}
            public void afterTextChanged(android.text.Editable e){}
        });
        populate.run();
        if(games) content.addView(text("Dica: a classificação inicial usa nomes de apps e pode não reconhecer todos os jogos.",10,0xFF8EA8CA,false));
    }

    private boolean looksLikeGame(String s) {
        String x=s.toLowerCase(Locale.ROOT);
        String[] words={"game","minecraft","roblox","free fire","pubg","stumble","cod","call of duty","mobile legends","brawl","clash","asphalt","gta","genshin","pokemon","emulator","play"};
        for(String w:words) if(x.contains(w)) return true;
        return false;
    }

    private View appRow(AppItem a) {
        LinearLayout row=card(); row.setOrientation(LinearLayout.HORIZONTAL); row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(10),dp(8),dp(10),dp(8));
        ImageView icon=new ImageView(this); icon.setImageDrawable(a.icon);
        row.addView(icon,new LinearLayout.LayoutParams(dp(42),dp(42)));
        LinearLayout labels=new LinearLayout(this); labels.setOrientation(LinearLayout.VERTICAL); labels.setPadding(dp(10),0,0,0);
        labels.addView(text(a.label,14,WHITE,true)); labels.addView(text(a.pkg,9,0xFF8EA8CA,false));
        row.addView(labels,new LinearLayout.LayoutParams(0,-2,1));
        TextView launch=text("ABRIR  ›",11,LIME,true); row.addView(launch);
        row.setOnClickListener(v -> {
            try { Intent i=getPackageManager().getLaunchIntentForPackage(a.pkg); if(i!=null) startActivity(i); }
            catch(Exception e){ Toast.makeText(this,"Não foi possível abrir este aplicativo.",Toast.LENGTH_SHORT).show(); }
        });
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(64)); p.setMargins(0,dp(3),0,dp(3));
        row.setLayoutParams(p); return row;
    }

    private void themesPage() {
        content.addView(section("NEXUS VISUAL LAB"));
        content.addView(text("Escolha a identidade visual do launcher. Os efeitos abaixo são aplicados à interface do NEXUS, não a todos os aplicativos do Android.",12,0xFFB8D3F5,false));
        String[] names={"Voxel Vivid","Cyber Lime","Crystal Depth","Pocket Classic","Ultra Performance"};
        String[] desc={"Blocos coloridos e brilho ciano","Contraste verde-lima e azul","Painéis translúcidos simulados","Visual limpo para economizar recursos","Animações reduzidas e menos partículas"};
        for(int i=0;i<names.length;i++) {
            final int index=i;
            LinearLayout c=card(); c.setOrientation(LinearLayout.VERTICAL); c.setPadding(dp(14),dp(12),dp(14),dp(12));
            c.addView(text(names[i],15,LIME,true)); c.addView(text(desc[i],11,0xFFB8D3F5,false));
            c.setOnClickListener(v->{
                getPreferences(0).edit().putInt("theme",index).apply();
                Toast.makeText(this,names[index]+" salvo. Algumas paletas serão expandidas nas próximas versões.",Toast.LENGTH_SHORT).show();
            });
            LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(72));p.setMargins(0,dp(6),0,dp(6));content.addView(c,p);
        }
        content.addView(section("PAPEL DE PAREDE"));
        content.addView(text("A arte original de referência acompanha o repositório. A seleção de imagens do sistema pode ser adicionada como próximo módulo.",12,0xFFB8D3F5,false));
    }

    private void systemPage() {
        content.addView(section("NEXUS SYSTEM MONITOR"));
        content.addView(text("Diagnóstico disponível no Android",13,WHITE,true));
        LinearLayout metrics=new LinearLayout(this); metrics.setOrientation(LinearLayout.HORIZONTAL);
        metrics.addView(metric("BATERIA", battery()+"%",LIME),new LinearLayout.LayoutParams(0,dp(86),1));
        metrics.addView(metric("MEMÓRIA APP", appMemory(),BLUE),new LinearLayout.LayoutParams(0,dp(86),1));
        metrics.addView(metric("SDK", String.valueOf(Build.VERSION.SDK_INT),0xFFFFD84D),new LinearLayout.LayoutParams(0,dp(86),1));
        content.addView(metrics);
        content.addView(section("DISPOSITIVO"));
        content.addView(info("Modelo",Build.MANUFACTURER+" "+Build.MODEL));
        content.addView(info("Android",Build.VERSION.RELEASE));
        content.addView(info("Arquitetura",android.os.Build.SUPPORTED_ABIS.length>0?android.os.Build.SUPPORTED_ABIS[0]:"Não disponível"));
        content.addView(info("Rede",networkState()));
        content.addView(section("LIMITES HONESTOS"));
        content.addView(text("O launcher não altera a potência do processador, não reduz o ping por mágica e não consegue aplicar shaders globais sobre outros aplicativos sem suporte do sistema. Os números exibidos são leituras disponíveis, não benchmarks inventados.",11,0xFFB8D3F5,false));
        Button settings=button("CONFIGURAÇÕES DO ANDROID");
        settings.setOnClickListener(v->{try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception ignored){}});
        content.addView(settings);
    }

    private int battery() {
        try { Intent i=registerReceiver(null,new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED)); int l=i.getIntExtra("level",-1),s=i.getIntExtra("scale",100); return s>0?(l*100/s):0; } catch(Exception e){return 0;}
    }
    private String appMemory() {
        Runtime r=Runtime.getRuntime(); long used=(r.totalMemory()-r.freeMemory())/1024/1024;
        return used+" MB";
    }
    private String networkState() {
        try {
            ConnectivityManager cm=(ConnectivityManager)getSystemService(CONNECTIVITY_SERVICE);
            Network n=cm.getActiveNetwork(); if(n==null)return "Desconectado";
            NetworkCapabilities c=cm.getNetworkCapabilities(n);
            if(c!=null&&c.hasTransport(NetworkCapabilities.TRANSPORT_WIFI))return "Wi-Fi conectado";
            if(c!=null&&c.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR))return "Dados móveis conectados";
            return "Conectado";
        }catch(Exception e){return "Não disponível";}
    }
    private View info(String k,String v) {
        LinearLayout row=card();row.setOrientation(LinearLayout.HORIZONTAL);row.setPadding(dp(12),dp(10),dp(12),dp(10));
        row.addView(text(k,12,0xFF8EA8CA,false),new LinearLayout.LayoutParams(0,-2,1));row.addView(text(v,12,WHITE,true));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,dp(44));p.setMargins(0,dp(3),0,dp(3));row.setLayoutParams(p);return row;
    }
    private View metric(String label,String value,int color) {
        LinearLayout c=card();c.setOrientation(LinearLayout.VERTICAL);c.setGravity(Gravity.CENTER);c.addView(text(value,19,color,true));c.addView(text(label,9,WHITE,true));return c;
    }
    private TextView section(String s) {
        TextView t=text(s,13,LIME,true);t.setPadding(0,dp(15),0,dp(6));return t;
    }
    private LinearLayout card() {
        LinearLayout l=new LinearLayout(this);l.setBackground(round(PANEL,18,0xFF174A7B));return l;
    }
    private TextView text(String s,int size,int color,boolean bold) {
        TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);
        if(bold)t.setTypeface(android.graphics.Typeface.DEFAULT,android.graphics.Typeface.BOLD);
        return t;
    }
    private Button button(String s) {
        Button b=new Button(this);b.setText(s);b.setTextColor(BG);b.setTextSize(12);b.setTypeface(null,1);
        b.setBackground(round(LIME,16,0));return b;
    }
    private GradientDrawable round(int color,int radius,int stroke) {
        GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));if(stroke!=0)d.setStroke(dp(1),stroke);return d;
    }
    private int dp(float n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}

    private class VoxelPanel extends View {
        Paint p=new Paint(3); Random rnd=new Random(73421);
        VoxelPanel(Context c){super(c);setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c); float w=getWidth(),h=getHeight();
            Paint bg=new Paint(); bg.setShader(new LinearGradient(0,0,w,h, new int[]{0xFF006FEA,0xFF061A43,0xFF00B7C9},null,Shader.TileMode.CLAMP));c.drawRoundRect(0,0,w,h,dp(22),dp(22),bg);
            p.setColor(0x5534E9FF);p.setStrokeWidth(dp(1));
            for(int i=0;i<8;i++){float y=h*(0.45f+i*0.07f);c.drawLine(0,y,w,y,p);}
            for(int i=0;i<9;i++){float x=w*i/8f;c.drawLine(w*.5f,h*.35f,x,h,p);}
            rnd.setSeed(73421);
            for(int i=0;i<28;i++){
                float x=rnd.nextFloat()*w,y=rnd.nextFloat()*h*.78f,sz=dp(8+rnd.nextInt(18));
                p.setColor(i%3==0?0xFFB7FF23:(i%3==1?0xFF00B7FF:0xFF2377FF));
                c.drawRect(x,y,x+sz,y+sz,p);p.setColor(0x667FFFFF);c.drawRect(x,y,x+sz,y+dp(3),p);
            }
            p.setColor(WHITE);p.setTypeface(Typeface.create("sans-serif-black",Typeface.BOLD));p.setTextSize(dp(23));c.drawText("REBOOT YOUR",dp(17),h*.62f,p);c.drawText("GAME UNIVERSE",dp(17),h*.62f+dp(28),p);
            p.setColor(LIME);p.setTextSize(dp(10));p.setTypeface(Typeface.DEFAULT_BOLD);c.drawText("PLAY  •  CUSTOMIZE  •  EVOLVE",dp(19),h*.62f+dp(49),p);
            p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(dp(2));p.setColor(LIME);c.drawRoundRect(2,2,w-2,h-2,dp(22),dp(22),p);p.setStyle(Paint.Style.FILL);
        }
    }
}
