<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
<title>Lueur</title>
<link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" />
<script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
<style>
  :root {
    --bg: #0B0F1A;
    --card: #151C2C;
    --border: rgba(255,255,255,0.08);
    --text: #F8FAFC;
    --muted: #94A3B8;
    --accent: #FF7E5F;
    --gold: #FBBF24;
    --blue: #60A5FA;
  }
  * { box-sizing: border-box; margin: 0; padding: 0; font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif; }
  body { background: var(--bg); color: var(--text); height: 100vh; display: flex; flex-direction: column; overflow: hidden; }
  header { padding: 14px 18px; display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid var(--border); }
  .brand { font-size: 20px; font-weight: 700; background: linear-gradient(90deg, #FF7E5F, #FEB47B); -webkit-background-clip: text; -webkit-text-fill-color: transparent; }
  .gps-btn { background: var(--card); border: 1px solid var(--border); color: var(--text); padding: 6px 12px; border-radius: 20px; font-size: 12px; cursor: pointer; }
  main { flex: 1; overflow-y: auto; padding: 16px; padding-bottom: 84px; }
  .tab-content { display: none; }
  .tab-content.active { display: block; }
  .api-banner { background: rgba(255,126,95,0.12); border: 1px solid rgba(255,126,95,0.35); border-radius: 14px; padding: 10px 14px; margin-bottom: 14px; display: flex; justify-content: space-between; align-items: center; font-size: 12px; color: #FEB47B; cursor: pointer; }
  .meta-bar { display: flex; justify-content: space-between; align-items: center; font-size: 12px; color: var(--muted); margin-bottom: 12px; padding: 0 2px; }
  .dual-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; margin-bottom: 14px; }
  .hero-card { background: linear-gradient(145deg, #1E1B3A, #2D1B2E, #3E2130); border-radius: 18px; padding: 14px; border: 1px solid var(--border); display: flex; flex-direction: column; justify-content: space-between; }
  .hero-card.sunrise-card { background: linear-gradient(145deg, #162238, #242442, #3A2A3B); }
  .hero-header { display: flex; justify-content: space-between; align-items: center; font-size: 12px; color: #CBD5E1; margin-bottom: 6px; }
  .hero-day { font-size: 11px; color: var(--muted); margin-bottom: 4px; }
  .score { font-size: 36px; font-weight: 800; color: #FEB47B; line-height: 1.05; }
  .sunrise-card .score { color: var(--gold); }
  .badge { display: inline-block; padding: 3px 8px; border-radius: 10px; font-size: 11px; font-weight: 600; background: rgba(255,126,95,0.2); color: #FEB47B; margin-top: 6px; width: fit-content; }
  .sunrise-card .badge { background: rgba(251,191,36,0.18); color: var(--gold); }
  .hero-details { margin-top: 12px; padding-top: 10px; border-top: 1px solid rgba(255,255,255,0.08); font-size: 11px; color: #CBD5E1; display: flex; flex-direction: column; gap: 5px; }
  .detail-line { display: flex; justify-content: space-between; }
  .card { background: var(--card); border-radius: 16px; padding: 16px; border: 1px solid var(--border); margin-bottom: 14px; }
  .card h3 { font-size: 13px; color: var(--muted); margin-bottom: 12px; text-transform: uppercase; letter-spacing: 0.5px; }
  .day-row { display: flex; justify-content: space-between; align-items: center; padding: 10px 0; border-bottom: 1px solid var(--border); font-size: 13px; }
  .day-row:last-child { border-bottom: none; }
  .day-name { width: 68px; text-transform: capitalize; font-weight: 600; }
  .day-slot { display: flex; align-items: center; gap: 6px; }
  .pill-score { font-weight: 700; padding: 2px 7px; border-radius: 8px; font-size: 12px; }
  .pill-sunrise { background: rgba(251,191,36,0.15); color: var(--gold); }
  .pill-sunset { background: rgba(255,126,95,0.18); color: #FEB47B; }
  .map-legend { display: flex; gap: 14px; font-size: 12px; color: var(--muted); margin-bottom: 10px; }
  #map { width: 100%; height: 66vh; border-radius: 16px; border: 1px solid var(--border); }
  .slider-wrap { margin: 14px 0; }
  input[type=range] { width: 100%; accent-color: var(--accent); }
  input[type=text] { width: 100%; padding: 11px 12px; border-radius: 10px; border: 1px solid var(--border); background: #0B0F1A; color: var(--text); font-size: 14px; margin-bottom: 10px; }
  .btn-primary { width: 100%; padding: 12px; border-radius: 12px; border: none; background: linear-gradient(90deg, #FF7E5F, #FEB47B); color: #0B0F1A; font-weight: 700; font-size: 14px; cursor: pointer; margin-top: 6px; }
  .btn-secondary { display: block; width: 100%; text-align: center; text-decoration: none; padding: 11px; border-radius: 12px; border: 1px solid var(--border); background: #0B0F1A; color: var(--text); font-weight: 600; font-size: 13px; cursor: pointer; margin-top: 10px; }
  .btn-danger { width: 100%; padding: 10px; border-radius: 12px; border: 1px solid rgba(248,113,113,0.3); background: transparent; color: #F87171; font-weight: 600; font-size: 13px; cursor: pointer; margin-top: 8px; }
  nav { position: fixed; bottom: 0; left: 0; right: 0; background: #0E1322; border-top: 1px solid var(--border); display: flex; padding: 10px 0; }
  .nav-item { flex: 1; text-align: center; color: var(--muted); font-size: 11px; cursor: pointer; }
  .nav-item.active { color: var(--accent); font-weight: 700; }
</style>
</head>
<body>

<header>
  <div class="brand">Lueur</div>
  <button class="gps-btn" onclick="locateUser()">📍 Ma position</button>
</header>

<main>
  <!-- TAB 1: PREVISIONS -->
  <div id="tab-forecast" class="tab-content active">
    <div id="api-banner" class="api-banner" style="display:none;" onclick="openSettingsTab()">
      <span>✨ Ajoutez votre clé Sunsethue pour des prévisions précises</span>
      <strong>Configurer →</strong>
    </div>

    <div class="meta-bar">
      <span id="loc-label">Chargement...</span>
      <span id="source-tag">Source : --</span>
    </div>

    <!-- PROCHAINS LEVER & COUCHER COTE A COTE -->
    <div class="dual-grid">
      <!-- CARTE LEVER -->
      <div class="hero-card sunrise-card">
        <div>
          <div class="hero-header">
            <span>🌅 Lever</span>
            <strong id="sr-time" style="font-size:15px;color:#F8FAFC;">--:--</strong>
          </div>
          <div id="sr-day" class="hero-day">--</div>
          <div id="sr-score" class="score">--%</div>
          <div id="sr-badge" class="badge">--</div>
        </div>
        <div class="hero-details">
          <div class="detail-line"><span style="color:var(--blue)">🌌 Bleue</span><strong id="sr-blue">--:--</strong></div>
          <div class="detail-line"><span style="color:var(--gold)">✨ Dorée</span><strong id="sr-golden">--:--</strong></div>
          <div class="detail-line"><span>🧭 Azimut</span><strong id="sr-az">--°</strong></div>
          <div class="detail-line"><span>☁️ Nuages</span><strong id="sr-clouds">--</strong></div>
        </div>
      </div>

      <!-- CARTE COUCHER -->
      <div class="hero-card">
        <div>
          <div class="hero-header">
            <span>🌇 Coucher</span>
            <strong id="ss-time" style="font-size:15px;color:#F8FAFC;">--:--</strong>
          </div>
          <div id="ss-day" class="hero-day">--</div>
          <div id="ss-score" class="score">--%</div>
          <div id="ss-badge" class="badge">--</div>
        </div>
        <div class="hero-details">
          <div class="detail-line"><span style="color:var(--gold)">✨ Dorée</span><strong id="ss-golden">--:--</strong></div>
          <div class="detail-line"><span style="color:var(--blue)">🌌 Bleue</span><strong id="ss-blue">--:--</strong></div>
          <div class="detail-line"><span>🧭 Azimut</span><strong id="ss-az">--°</strong></div>
          <div class="detail-line"><span>☁️ Nuages</span><strong id="ss-clouds">--</strong></div>
        </div>
      </div>
    </div>

    <!-- TABLEAU MULTI-JOURS UNIFIE -->
    <div class="card">
      <h3>Prévisions à venir (Lever & Coucher)</h3>
      <div id="days-list">Chargement des données...</div>
    </div>
  </div>

  <!-- TAB 2: CARTE -->
  <div id="tab-map" class="tab-content">
    <div style="font-size:13px;color:var(--muted);margin-bottom:8px;">
      Touchez la carte pour évaluer un spot photo.
    </div>
    <div class="map-legend">
      <span><strong style="color:var(--gold)">---</strong> Lever (<span id="map-sr-az">--°</span>)</span>
      <span><strong style="color:var(--accent)">---</strong> Coucher (<span id="map-ss-az">--°</span>)</span>
    </div>
    <div id="map"></div>
  </div>

  <!-- TAB 3: ALERTES -->
  <div id="tab-alerts" class="tab-content">
    <div class="card">
      <h3>Alertes automatiques Android</h3>
      <p style="font-size:13px;color:var(--muted);line-height:1.5;margin-bottom:12px;">
        Lueur vérifie automatiquement la météo en arrière-plan toutes les 6 heures et vous envoie une notification si le ciel dépasse votre seuil.
      </p>
      <div class="slider-wrap">
        <div style="display:flex;justify-content:space-between;font-size:14px;margin-bottom:6px;">
          <span>Seuil minimum</span>
          <strong id="thresh-val" style="color:var(--accent)">70%</strong>
        </div>
        <input type="range" id="thresh-slider" min="40" max="95" value="70" oninput="updateThreshold(this.value)" />
      </div>
      <button class="btn-primary" onclick="triggerTestNotif()">Tester une notification Android</button>
    </div>
  </div>

  <!-- TAB 4: PARAMETRES -->
  <div id="tab-settings" class="tab-content">
    <div class="card">
      <h3>Clé API Sunsethue (personnelle)</h3>
      <p style="font-size:13px;color:var(--muted);line-height:1.5;margin-bottom:12px;">
        Chaque utilisateur peut entrer sa propre clé gratuite Sunsethue. Elle reste enregistrée uniquement sur cet appareil. Sans clé, l'application utilise Open-Meteo automatiquement.
      </p>
      <input type="text" id="api-key-input" placeholder="Collez votre clé API Sunsethue ici" />
      <button class="btn-primary" onclick="saveApiKey()">Enregistrer ma clé API</button>
      <button class="btn-danger" onclick="clearApiKey()">Supprimer la clé (revenir à Open-Meteo)</button>
      <div id="api-status" style="font-size:12px;color:#FEB47B;margin-top:10px;"></div>
    </div>

    <div class="card">
      <h3>Pas encore de clé API ?</h3>
      <p style="font-size:13px;color:var(--muted);line-height:1.5;margin-bottom:8px;">
        Créez un compte gratuit (plan Personal) sur Sunsethue en 1 minute pour obtenir votre clé personnelle.
      </p>
      <a class="btn-secondary" href="https://sunsethue.com/api" target="_blank">🔗 Obtenir une clé gratuite sur Sunsethue</a>
    </div>
  </div>
</main>

<nav>
  <div id="nav-forecast" class="nav-item active" onclick="switchTab('forecast', this)">☀️ Prévisions</div>
  <div id="nav-map" class="nav-item" onclick="switchTab('map', this)">🗺️ Carte</div>
  <div id="nav-alerts" class="nav-item" onclick="switchTab('alerts', this)">🔔 Alertes</div>
  <div id="nav-settings" class="nav-item" onclick="switchTab('settings', this)">⚙️ Paramètres</div>
</nav>

<script>
  let lat = 48.8566, lon = 2.3522;
  let threshold = parseInt(localStorage.getItem('lueur_threshold') || '70', 10);
  let sunsethueData = null, openMeteoData = null;
  let map = null, marker = null, srLine = null, ssLine = null;
  let sunriseAzimuth = 105, sunsetAzimuth = 255;

  document.getElementById('thresh-slider').value = threshold;
  document.getElementById('thresh-val').innerText = threshold + '%';

  const savedKey = localStorage.getItem('sunsethue_key') || '';
  document.getElementById('api-key-input').value = savedKey;

  function openSettingsTab() {
    switchTab('settings', document.getElementById('nav-settings'));
  }

  function saveApiKey() {
    const key = document.getElementById('api-key-input').value.trim();
    localStorage.setItem('sunsethue_key', key);
    document.getElementById('api-status').innerText = key
      ? "Clé enregistrée, connexion à Sunsethue..."
      : "Aucune clé enregistrée (mode Open-Meteo).";
    syncAndroid();
    fetchForecast();
  }

  function clearApiKey() {
    localStorage.removeItem('sunsethue_key');
    document.getElementById('api-key-input').value = '';
    document.getElementById('api-status').innerText = "Clé supprimée. Mode Open-Meteo actif.";
    syncAndroid();
    fetchForecast();
  }

  function switchTab(id, el) {
    document.querySelectorAll('.tab-content').forEach(t => t.classList.remove('active'));
    document.querySelectorAll('.nav-item').forEach(n => n.classList.remove('active'));
    document.getElementById('tab-' + id).classList.add('active');
    el.classList.add('active');
    if (id === 'map') initMap();
  }

  function computeScore(low, mid, high) {
    const canvas = Math.min(65, high * 0.55 + mid * 0.45);
    const penalty = low * 0.65;
    return Math.max(5, Math.min(98, Math.round(35 + canvas - penalty)));
  }

  function scoreLabel(s) {
    if (s >= 80) return 'Exceptionnel 🔥';
    if (s >= 65) return 'Très beau ✨';
    if (s >= 45) return 'Correct 🌤️';
    return 'Faible ☁️';
  }

  function formatTime(isoStr) {
    if (!isoStr) return '--:--';
    const d = new Date(isoStr);
    if (isNaN(d)) return isoStr.slice(11, 16);
    return d.toLocaleTimeString('fr-FR', { hour: '2-digit', minute: '2-digit' });
  }

  function formatDayTag(isoStr) {
    if (!isoStr) return '';
    const d = new Date(isoStr);
    if (isNaN(d)) return '';
    const now = new Date();
    const tom = new Date();
    tom.setDate(now.getDate() + 1);
    const dLoc = d.toLocaleDateString('fr-FR');
    if (dLoc === now.toLocaleDateString('fr-FR')) return "Aujourd'hui";
    if (dLoc === tom.toLocaleDateString('fr-FR')) return "Demain";
    return d.toLocaleDateString('fr-FR', { weekday: 'short', day: 'numeric' });
  }

  function addMins(isoStr, mins) {
    const d = new Date(isoStr);
    d.setMinutes(d.getMinutes() + mins);
    return d.toTimeString().slice(0, 5);
  }

  async function fetchForecast() {
    const apiKey = (localStorage.getItem('sunsethue_key') || '').trim();
    document.getElementById('api-banner').style.display = apiKey ? 'none' : 'flex';
    sunsethueData = null;

    if (apiKey) {
      try {
        if (window.AndroidLueur && window.AndroidLueur.fetchSunsethue) {
          const raw = window.AndroidLueur.fetchSunsethue(lat, lon, apiKey);
          if (!raw) {
            document.getElementById('api-status').innerText = "Aucune réponse de Sunsethue. Mode Open-Meteo actif.";
          } else if (raw.startsWith('ERROR_HTTP:')) {
            const parts = raw.split(':');
            document.getElementById('api-status').innerText = "Clé ou requête refusée par Sunsethue (code " + (parts[1] || '?') + "). Mode Open-Meteo actif.";
          } else if (raw.startsWith('ERROR_NET:')) {
            document.getElementById('api-status').innerText = "Erreur réseau Sunsethue (" + raw.replace('ERROR_NET:', '') + "). Mode Open-Meteo actif.";
          } else {
            const json = JSON.parse(raw);
            if (json && json.data && json.data.length > 0) {
              sunsethueData = json.data;
              document.getElementById('api-status').innerText = "Connecté à Sunsethue ✅ (alertes synchronisées)";
            } else {
              document.getElementById('api-status').innerText = "Réponse Sunsethue vide. Mode Open-Meteo actif.";
            }
          }
        } else {
          const res = await fetch(`https://api.sunsethue.com/forecast?latitude=${lat}&longitude=${lon}`, {
            headers: { 'x-api-key': apiKey }
          });
          if (res.ok) {
            const json = await res.json();
            if (json && json.data && json.data.length > 0) {
              sunsethueData = json.data;
              document.getElementById('api-status').innerText = "Connecté à Sunsethue ✅";
            }
          } else {
            document.getElementById('api-status').innerText = "Clé refusée par Sunsethue (code " + res.status + "). Mode Open-Meteo actif.";
          }
        }
      } catch (e) {
        document.getElementById('api-status').innerText = "Impossible de joindre Sunsethue (" + (e.message || e) + "). Mode Open-Meteo actif.";
      }
    }

    try {
      const url = `https://api.open-meteo.com/v1/forecast?latitude=${lat}&longitude=${lon}&daily=sunrise,sunset&hourly=cloud_cover_low,cloud_cover_mid,cloud_cover_high&timezone=auto&forecast_days=5`;
      const res = await fetch(url);
      openMeteoData = await res.json();
    } catch (e) {}

    syncAndroid();
    render();
  }

  function fillSunsethueCard(prefix, item, defaultAz) {
    if (!item) return defaultAz;
    const score = Math.round((item.quality || 0) * 100);
    const az = Math.round(item.direction || defaultAz);
    document.getElementById(prefix + '-time').innerText = formatTime(item.time);
    document.getElementById(prefix + '-day').innerText = formatDayTag(item.time);
    document.getElementById(prefix + '-score').innerText = score + '%';
    document.getElementById(prefix + '-badge').innerText = item.quality_text || scoreLabel(score);
    document.getElementById(prefix + '-az').innerText = az + '°';
    document.getElementById(prefix + '-golden').innerText = item.magics && item.magics.golden_hour
      ? `${formatTime(item.magics.golden_hour[0])}-${formatTime(item.magics.golden_hour[1])}`
      : '--:--';
    document.getElementById(prefix + '-blue').innerText = item.magics && item.magics.blue_hour
      ? `${formatTime(item.magics.blue_hour[0])}-${formatTime(item.magics.blue_hour[1])}`
      : '--:--';
    document.getElementById(prefix + '-clouds').innerText = item.cloud_cover != null
      ? Math.round(item.cloud_cover * 100) + '%'
      : '--';
    return az;
  }

  function render() {
    document.getElementById('loc-label').innerText = `${lat.toFixed(3)}°N, ${lon.toFixed(3)}°E`;

    if (sunsethueData) {
      const sunrises = sunsethueData.filter(item => item.type === 'sunrise');
      const sunsets = sunsethueData.filter(item => item.type === 'sunset');

      if (sunrises.length > 0 || sunsets.length > 0) {
        document.getElementById('source-tag').innerText = 'Source : Sunsethue ✨';
        if (sunrises[0]) sunriseAzimuth = fillSunsethueCard('sr', sunrises[0], 105);
        if (sunsets[0]) sunsetAzimuth = fillSunsethueCard('ss', sunsets[0], 255);

        const byDate = {};
        sunsethueData.forEach(item => {
          const dObj = new Date(item.time);
          const key = isNaN(dObj) ? item.time.slice(0, 10) : dObj.toLocaleDateString('fr-CA');
          if (!byDate[key]) byDate[key] = { dateObj: dObj, sunrise: null, sunset: null };
          byDate[key][item.type] = item;
        });

        const daysHtml = Object.keys(byDate).sort().map(key => {
          const entry = byDate[key];
          const dName = entry.dateObj.toLocaleDateString('fr-FR', { weekday: 'short', day: 'numeric' });
          const srHtml = entry.sunrise
            ? `<div class="day-slot"><span style="color:var(--muted);font-size:12px;">🌅 ${formatTime(entry.sunrise.time)}</span><span class="pill-score pill-sunrise">${Math.round((entry.sunrise.quality || 0) * 100)}%</span></div>`
            : `<div class="day-slot"><span style="color:var(--muted);font-size:12px;">🌅 --:--</span></div>`;
          const ssHtml = entry.sunset
            ? `<div class="day-slot"><span style="color:var(--muted);font-size:12px;">🌇 ${formatTime(entry.sunset.time)}</span><span class="pill-score pill-sunset">${Math.round((entry.sunset.quality || 0) * 100)}%</span></div>`
            : `<div class="day-slot"><span style="color:var(--muted);font-size:12px;">🌇 --:--</span></div>`;
          return `<div class="day-row">
            <span class="day-name">${dName}</span>
            ${srHtml}
            ${ssHtml}
          </div>`;
        }).join('');

        document.getElementById('days-list').innerHTML = daysHtml;
        updateMapLabels();
        if (map) updateMapVisuals();
        return;
      }
    }

    if (!openMeteoData) return;
    document.getElementById('source-tag').innerText = 'Source : Open-Meteo (gratuit)';
    sunriseAzimuth = 105;
    sunsetAzimuth = 255;

    const srStr = openMeteoData.daily.sunrise[0];
    const srH = parseInt(srStr.slice(11, 13), 10);
    const srLow = openMeteoData.hourly.cloud_cover_low[srH] || 0;
    const srMid = openMeteoData.hourly.cloud_cover_mid[srH] || 0;
    const srHigh = openMeteoData.hourly.cloud_cover_high[srH] || 0;
    const srScore = computeScore(srLow, srMid, srHigh);

    document.getElementById('sr-time').innerText = srStr.slice(11, 16);
    document.getElementById('sr-day').innerText = "Aujourd'hui";
    document.getElementById('sr-score').innerText = srScore + '%';
    document.getElementById('sr-badge').innerText = scoreLabel(srScore);
    document.getElementById('sr-az').innerText = '~105°';
    document.getElementById('sr-blue').innerText = `${addMins(srStr, -30)}-${srStr.slice(11, 16)}`;
    document.getElementById('sr-golden').innerText = `${srStr.slice(11, 16)}-${addMins(srStr, 45)}`;
    document.getElementById('sr-clouds').innerText = `${Math.round((srLow + srMid + srHigh) / 3)}%`;

    const ssStr = openMeteoData.daily.sunset[0];
    const ssH = parseInt(ssStr.slice(11, 13), 10);
    const ssLow = openMeteoData.hourly.cloud_cover_low[ssH] || 0;
    const ssMid = openMeteoData.hourly.cloud_cover_mid[ssH] || 0;
    const ssHigh = openMeteoData.hourly.cloud_cover_high[ssH] || 0;
    const ssScore = computeScore(ssLow, ssMid, ssHigh);

    document.getElementById('ss-time').innerText = ssStr.slice(11, 16);
    document.getElementById('ss-day').innerText = "Aujourd'hui";
    document.getElementById('ss-score').innerText = ssScore + '%';
    document.getElementById('ss-badge').innerText = scoreLabel(ssScore);
    document.getElementById('ss-az').innerText = '~255°';
    document.getElementById('ss-golden').innerText = `${addMins(ssStr, -45)}-${ssStr.slice(11, 16)}`;
    document.getElementById('ss-blue').innerText = `${ssStr.slice(11, 16)}-${addMins(ssStr, 30)}`;
    document.getElementById('ss-clouds').innerText = `${Math.round((ssLow + ssMid + ssHigh) / 3)}%`;

    const daysHtml = openMeteoData.daily.time.map((day, i) => {
      const evSr = openMeteoData.daily.sunrise[i];
      const hSr = i * 24 + parseInt(evSr.slice(11, 13), 10);
      const sSr = computeScore(
        openMeteoData.hourly.cloud_cover_low[hSr] || 0,
        openMeteoData.hourly.cloud_cover_mid[hSr] || 0,
        openMeteoData.hourly.cloud_cover_high[hSr] || 0
      );

      const evSs = openMeteoData.daily.sunset[i];
      const hSs = i * 24 + parseInt(evSs.slice(11, 13), 10);
      const sSs = computeScore(
        openMeteoData.hourly.cloud_cover_low[hSs] || 0,
        openMeteoData.hourly.cloud_cover_mid[hSs] || 0,
        openMeteoData.hourly.cloud_cover_high[hSs] || 0
      );

      const dName = new Date(day).toLocaleDateString('fr-FR', { weekday: 'short', day: 'numeric' });
      return `<div class="day-row">
        <span class="day-name">${dName}</span>
        <div class="day-slot"><span style="color:var(--muted);font-size:12px;">🌅 ${evSr.slice(11, 16)}</span><span class="pill-score pill-sunrise">${sSr}%</span></div>
        <div class="day-slot"><span style="color:var(--muted);font-size:12px;">🌇 ${evSs.slice(11, 16)}</span><span class="pill-score pill-sunset">${sSs}%</span></div>
      </div>`;
    }).join('');

    document.getElementById('days-list').innerHTML = daysHtml;
    updateMapLabels();
    if (map) updateMapVisuals();
  }

  function updateMapLabels() {
    document.getElementById('map-sr-az').innerText = sunriseAzimuth + '°';
    document.getElementById('map-ss-az').innerText = sunsetAzimuth + '°';
  }

  function initMap() {
    if (!map) {
      map = L.map('map').setView([lat, lon], 11);
      L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', { attribution: '© OSM' }).addTo(map);
      map.on('click', e => {
        lat = e.latlng.lat;
        lon = e.latlng.lng;
        fetchForecast();
      });
    }
    setTimeout(() => { map.invalidateSize(); updateMapVisuals(); }, 150);
  }

  function updateMapVisuals() {
    if (!map) return;
    if (marker) map.removeLayer(marker);
    if (srLine) map.removeLayer(srLine);
    if (ssLine) map.removeLayer(ssLine);

    marker = L.marker([lat, lon]).addTo(map);

    const srRad = sunriseAzimuth * Math.PI / 180;
    srLine = L.polyline(
      [[lat, lon], [lat + 0.08 * Math.cos(srRad), lon + 0.12 * Math.sin(srRad)]],
      { color: '#FBBF24', weight: 4, dashArray: '6,6' }
    ).addTo(map);

    const ssRad = sunsetAzimuth * Math.PI / 180;
    ssLine = L.polyline(
      [[lat, lon], [lat + 0.08 * Math.cos(ssRad), lon + 0.12 * Math.sin(ssRad)]],
      { color: '#FF7E5F', weight: 4, dashArray: '6,6' }
    ).addTo(map);

    map.panTo([lat, lon]);
  }

  function locateUser() {
    if (navigator.geolocation) {
      navigator.geolocation.getCurrentPosition(pos => {
        lat = pos.coords.latitude;
        lon = pos.coords.longitude;
        fetchForecast();
      });
    }
  }

  function updateThreshold(val) {
    threshold = parseInt(val, 10);
    localStorage.setItem('lueur_threshold', threshold);
    document.getElementById('thresh-val').innerText = threshold + '%';
    syncAndroid();
  }

  function syncAndroid() {
    const apiKey = (localStorage.getItem('sunsethue_key') || '').trim();
    if (window.AndroidLueur) {
      window.AndroidLueur.saveSettings(lat, lon, threshold, true);
      if (window.AndroidLueur.saveApiKey) {
        window.AndroidLueur.saveApiKey(apiKey);
      }
    }
  }

  function triggerTestNotif() {
    if (window.AndroidLueur) {
      window.AndroidLueur.sendTestNotification("Lueur — Ciel exceptionnel (88%)", "Coucher de soleil flamboyant prévu ce soir. Préparez votre boîtier !");
    } else {
      alert("Notification simulée : Ciel exceptionnel (88%) !");
    }
  }

  fetchForecast();
</script>
</body>
</html>
