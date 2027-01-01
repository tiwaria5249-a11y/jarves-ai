# JARVIS Android + Secure AI Backend (Hindi guide)

## 1) Backend ko deploy karna (mobile browser se)
1. Is ZIP ko extract karke saare project files GitHub repository me upload karein. `.github` folder bhi upload hona chahiye.
2. GitHub repository me `backend/server.js`, `backend/package.json`, aur `render.yaml` maujood hone chahiye.
3. Kisi parent/guardian ki madad se Render par Web Service create karein aur isi GitHub repository ko connect karein. Root Directory `backend`, Build Command `npm install`, Start Command `npm start` rakhein.
4. Render ke Environment settings me `OPENAI_API_KEY` naam ka secret variable banayein aur apni key uske value field me paste karein. `OPENAI_MODEL` ko `gpt-6.2-sol` rakhein. Key ko GitHub files, Android app, chat ya screenshot me kabhi paste na karein.
5. Deploy hone ke baad service URL note karein, jaise `https://your-service.onrender.com`. Browser me uske aage `/health` kholne par `ok: true` aana chahiye.

## 2) Android app ko backend se connect karna
1. `app/src/main/java/com/axiom/jarvis/MainActivity.kt` kholein.
2. `BACKEND_URL` me placeholder ko apne URL ke saath badlein: `https://YOUR-RENDER-SERVICE.onrender.com/chat`
3. File save karein. GitHub par changes upload/commit karein.
4. GitHub → Actions → `Build JARVIS APK` → Run workflow. Build complete hone par `JARVIS-debug-APK` artifact download karke extract karein.

## Suraksha aur kharch
- API key sirf backend host ke secret Environment Variable me rahe. Agar key kabhi GitHub/chat/screenshot me chali gayi ho to use turant revoke karke nayi key banayein.
- API usage ChatGPT subscription se alag bill hota hai; pehle billing/usage limits guardian ke saath check karein.
- Backend ko public internet par expose karne se koi bhi endpoint hit kar sakta hai; is starter ko personal testing ke liye hi rakhein, public distribution se pehle authentication/rate limits add karein.
- Android app me sirf HTTPS URL use karein.
- “Hey JARVIS” listener experimental hai aur Android battery/microphone restrictions ke kaaran hamesha background me nahi chalega.
