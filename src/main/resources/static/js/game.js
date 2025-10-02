(() => {
  const overlay = document.getElementById('overlay');
  const card = document.getElementById('card');

  let running = false;
  let timers = [];
  let spawned = 0;
  const MAX_SPROUTS = 80;

  function safeSetInterval(fn, ms){ const id = setInterval(fn, ms); timers.push(()=>clearInterval(id)); return id; }
  function safeSetTimeout(fn, ms){ const id = setTimeout(fn, ms); timers.push(()=>clearTimeout(id)); return id; }

  function stopAll(){
    timers.forEach(fn=>{ try{fn();}catch(e){} });
    timers = [];
    running = false;
    overlay.innerHTML = '';
    document.body.classList.remove('shake');
    card.classList.remove('glitchText');
    document.querySelectorAll('.sprout, .fullscreen-fake, .mini-window, .bsod').forEach(n=>n.remove());
    spawned = 0;
    document.body.style.background = '';
  }

  function createSprout(){
    if(spawned >= MAX_SPROUTS) return;
    const s = document.createElement('div');
    s.className = 'sprout';
    s.style.left = Math.random()*90+'vw';
    s.style.top = Math.random()*90+'vh';
    s.style.fontSize = (10 + Math.random()*28)+'px';
    s.style.opacity = (0.4 + Math.random()*0.6);
    s.textContent = ['ERROR','404','⚠','SYSTEM','!!!!!','ANOMALY'][Math.floor(Math.random()*7)];
    overlay.appendChild(s);
    spawned++;
    safeSetTimeout(()=>s.remove(), 2000);
  }

  function spawnFullscreen(){
    const fs = document.createElement('div');
    fs.className = 'fullscreen-fake';
    fs.textContent='SYSTEM ERROR';
    overlay.appendChild(fs);
    safeSetTimeout(()=>fs.remove(), 1500);
  }

  function spawnMiniWindow(){
    const w = document.createElement('div');
    w.className = 'mini-window';
    w.style.position = 'fixed';
    w.style.left = Math.random()*(window.innerWidth-250)+'px';
    w.style.top = Math.random()*(window.innerHeight-120)+'px';
    w.style.width = '200px';
    w.style.background = '#fff';
    w.style.border = '1px solid #000';
    w.style.fontFamily = 'sans-serif';
    w.style.fontSize = '12px';
    w.style.color = '#000';
    w.style.zIndex = 9000;
    w.style.padding = '4px';

    w.innerHTML = `
      <div style="font-weight:bold; background:#ccc; padding:2px; cursor:default;">注意</div>
      <div style="padding:4px;">このウィンドウは演出です。</div>
      <div style="text-align:right;">
        <button style="font-size:11px;" onclick="this.parentNode.parentNode.remove()">OK</button>
      </div>
    `;

    overlay.appendChild(w);

    // 3～5秒で自動削除
    safeSetTimeout(()=>{ if(w.parentNode) w.remove(); }, 3000 + Math.random()*2000);
  }


  // ブルスク演出
  function spawnBlueScreen(){
    const bs = document.createElement('div');
    bs.className = 'bsod fullscreen-fake';
    bs.style.background = '#0078d7';
    bs.style.color = 'white';
    bs.style.fontSize = '1.2rem';
    bs.style.display = 'flex';
    bs.style.flexDirection = 'column';
    bs.style.justifyContent = 'center';
    bs.style.alignItems = 'center';
    bs.style.textAlign = 'center';
    bs.innerHTML = `
      <div>:(</div>
      <div>あなたのPCは問題が発生しました</div>
      <div>エラーコード: 0xDEMO1234</div>
      <div>Escキーまたは「解除」ボタンで復帰できます</div>
    `;
    overlay.appendChild(bs);
    safeSetTimeout(()=>bs.remove(), 4000);
  }

  // 激しめ演出
  document.getElementById('trigger').addEventListener('click', () => {
    if(running) return;
    running = true;

    document.body.classList.add('shake');
    safeSetTimeout(()=>document.body.classList.remove('shake'), 2500);
    card.classList.add('glitchText');
    card.querySelector('h1').setAttribute('data-text', card.querySelector('h1').textContent);

    for(let i=0;i<MAX_SPROUTS;i++){
      safeSetTimeout(createSprout, i*100);
    }

    // ブルスク演出
    safeSetTimeout(spawnBlueScreen, 4000);

    // フルスクリーン演出
    safeSetTimeout(spawnFullscreen, 1500);

    // 小ウィンドウ
    for(let i=0;i<6;i++){
      safeSetTimeout(spawnMiniWindow, i*200);
    }
  });

  // 軽め演出
  document.getElementById('soft').addEventListener('click', () => {
    if(running) return;
    running = true;

    card.classList.add('glitchText');
    card.querySelector('h1').setAttribute('data-text', card.querySelector('h1').textContent);
    safeSetTimeout(()=>card.classList.remove('glitchText'), 2500);

    for(let i=0;i<3;i++){
      safeSetTimeout(spawnMiniWindow, i*300);
    }
  });

  // 手動文字増殖
  document.getElementById('spawnText').addEventListener('click', () => {
    for(let i=0;i<6;i++) safeSetTimeout(createSprout, i*100);
  });

  // ウィンドウポップ
  document.getElementById('openWindows').addEventListener('click', () => {
    for(let i=0;i<4;i++) safeSetTimeout(spawnMiniWindow, i*200);
  });
  
  function spawnTenorGif(duration = 3000){
    const g = document.createElement('img');
    g.src = '/images/tenor.gif';
    g.className = 'fullscreen-fake';
    
    // 横に広げる
    g.style.width = '90vw';      // 横幅90%に広げる
    g.style.height = 'auto';     // 高さは自動で比率保持
    g.style.objectFit = 'contain';
    
    g.style.pointerEvents = 'none';
    g.style.background = 'transparent';
    g.style.display = 'flex';
    g.style.justifyContent = 'center';
    g.style.alignItems = 'center';
    g.style.position = 'fixed';
    g.style.top = '50%';
    g.style.left = '50%';
    g.style.transform = 'translate(-50%, -50%)';
    g.style.zIndex = 10000;
    
    overlay.appendChild(g);

    safeSetTimeout(()=>g.remove(), duration);
  }



  // ボタンで呼ぶ
  document.getElementById('gifButton').addEventListener('click', () => {
    spawnTenorGif(10000); // 10秒表示
  });



  // 解除ボタン
  document.getElementById('reset').addEventListener('click', stopAll);

  // トップに戻るボタン（存在する場合）
  const backTopBtn = document.getElementById('backTop');
  if(backTopBtn){
    backTopBtn.addEventListener('click', ()=>{
      stopAll();
      window.location.href = '/';
    });
  }

  // Escキーでも解除
  window.addEventListener('keydown', e => { if(e.key==='Escape') stopAll(); });

})();
