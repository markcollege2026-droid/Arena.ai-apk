# Live site audit

Run: https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/50625833078
UTC: 2026-12-20 12:36:13

| Probe | HTTP | Requested | Effective |
| --- | --- | --- | --- |
| main-root | 200 | https://arena.ai/ | https://arena.ai/ |
| main-agent | 200 | https://arena.ai/agent | https://arena.ai/agent |
| main-code | 200 | https://arena.ai/code | https://arena.ai/code |
| main-leaderboard | 403 | https://arena.ai/leaderboard | https://arena.ai/leaderboard |
| main-agent-leaderboard | 403 | https://arena.ai/leaderboard/agent | https://arena.ai/leaderboard/agent |
| main-search | 200 | https://arena.ai/history/search | https://arena.ai/history/search |
| main-terms | 200 | https://arena.ai/terms-of-use | https://help.arena.ai/articles/5629909088-terms-of-use |
| main-privacy | 200 | https://arena.ai/privacy-policy | https://help.arena.ai/articles/3765052346-privacy-policy |
| main-changelog | 200 | https://arena.ai/company/product-changelog | https://arena.ai/company/product-changelog |
| main-about | 200 | https://arena.ai/about | https://arena.ai/company/about |
| main-blog | 200 | https://arena.ai/blog | https://arena.ai/blog |
| main-blog-connectors | 200 | https://arena.ai/blog/connectors-in-agent-mode | https://arena.ai/blog/connectors-in-agent-mode |
| main-blog-coding | 200 | https://arena.ai/blog/coding-in-agent-mode | https://arena.ai/blog/coding-in-agent-mode |
| main-cms | 200 | https://arena.ai/cms/ | https://arena.ai/blog |
| host-www | 200 | https://www.arena.ai/ | https://arena.ai/ |
| host-auth | 404 | https://auth.arena.ai/ | https://auth.arena.ai/ |
| host-cdn | 404 | https://cdn.arena.ai/ | https://cdn.arena.ai/ |
| host-agent | 200 | https://agent.arena.ai/ | https://arena.ai/agent |
| host-code | 200 | https://code.arena.ai/ | https://arena.ai/code |
| host-indexable | 404 | https://indexable.arena.ai/ | https://indexable.arena.ai/ |
| host-blog | 522 | https://blog.arena.ai/ | https://blog.arena.ai/ |
| host-news | 522 | https://news.arena.ai/ | https://news.arena.ai/ |
| host-help | 200 | https://help.arena.ai/ | https://help.arena.ai/ |
| host-status | 200 | https://status.arena.ai/ | https://status.arena.ai/ |
| host-trust | 403 | https://trust.arena.ai/ | https://trust.arena.ai/ |
| docs-connectors | 200 | https://help.arena.ai/articles/6934758149-connect-your-apps-to-arena | https://help.arena.ai/articles/6934758149-connect-your-apps-to-arena |
| docs-agent | 200 | https://help.arena.ai/articles/5432423882-how-to-use-agent-mode | https://help.arena.ai/articles/5432423882-how-to-use-agent-mode |
| docs-coding | 200 | https://help.arena.ai/articles/1655691990-how-to-use-coding-in-agent-mode | https://help.arena.ai/articles/1655691990-how-to-use-coding-in-agent-mode |
| docs-account | 200 | https://help.arena.ai/articles/7258407731-arena-how-to-create-an-account | https://help.arena.ai/articles/7258407731-arena-how-to-create-an-account |
| oauth-google | 200 | https://accounts.google.com/o/oauth2/v2/auth?response_type=code&client_id=example.invalid&redirect_uri=https%3A%2F%2Farena.ai%2F | https://accounts.google.com/signin/oauth/error?authError=Cg9pbnZhbGlkX3JlcXVlc3QSIU1pc3NpbmcgcmVxdWlyZWQgcGFyYW1ldGVyOiBzY29wZRo3aHR0cHM6Ly9kZXZlbG9wZXJzLmdvb2dsZS5jb20vaWRlbnRpdHkvcHJvdG9jb2xzL29hdXRoMiCQAw&flowName=GeneralOAuthFlow&client_id=example.invalid&as=S1712194921%3A1797770119436249&aes=AYsA2T1t8YatoJsXRk2psKE3xII0 |
| oauth-github | 200 | https://github.com/login/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://github.com/login?client_id=example&return_to=%2Flogin%2Foauth%2Fauthorize%3Fclient_id%3Dexample%26redirect_uri%3Dhttps%253A%252F%252Farena.ai%252F%26response_type%3Dcode |
| oauth-notion | 200 | https://api.notion.com/v1/oauth/authorize?owner=user&response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://app.notion.com/install-integration?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F&owner=user |
| oauth-linear | 200 | https://linear.app/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://linear.app/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F |
| oauth-supabase | 400 | https://api.supabase.com/v1/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://api.supabase.com/v1/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F |
| oauth-vercel | 200 | https://vercel.com/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://vercel.com/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F |
| oauth-dropbox | 200 | https://www.dropbox.com/oauth2/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://www.dropbox.com/oauth2/authorize_error?client_id=example&error_detail=Invalid+client_id%3A+%22example%22.&error_name=unknown_client_id |
| link-jobs | 200 | https://jobs.ashbyhq.com/arena | https://jobs.ashbyhq.com/arena |
| link-discord | 200 | https://discord.com/invite/LMArena | https://discord.com/invite/LMArena |
| link-youtube | 200 | https://www.youtube.com/watch?v=79sSH0Y8FA4 | https://www.youtube.com/watch?v=79sSH0Y8FA4 |
| link-x | 403 | https://x.com/arena | https://x.com/arena |

## Script references to OAuth/connector hosts
```text
 tx:if(ei)return(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)(D.f,{}),(0,t.jsx)(A.f,{header:(0,t.jsx)(T.f,{inHomepage:!0}),connectorsEnabled:E,hero:(0,t.jsx)(tc,{evaluationFormProps:ef,textAreaRef:b,fileInputRef:_,layout:"homepageHero"})})]});return(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)(D
!==eI?($=(0,t.jsx)(x.f,{onAction:eI}),ef[39]=eI,ef[40]=$):$=ef[40],ef[41]!==ey||ef[42]!==eT?(J=(0,t.jsx)(O,{onAction:eT,connectorsEnabled:ey}),ef[41]=ey,ef[42]=eT,ef[43]=J):J=ef[43],ef[44]!==eM?(Q=(0,t.jsx)(m.f,{onExampleOpen:(e,t)=>eM("community",e,t),onJoinCommunityClick:()=>eM("communit
"connector_prompt_clicked",params:{prompt_id:e,connector_slug:n,source:"landing"}})},"N",0,function(e,n){t.analytics.capture({action:"connector_toggled",params:{slug:e,enabled:n}})},"D",0,function(e){return 0===e.len
()=>{k.current||(k.current=!0,m(d.linkToken),(0,y.W)(d.slug,"failed"),p(d.slug),(0,_.f)(f("linkLoadFailed"),void 0,{id:"connector-link-load-failed",duration:1/0,closeButton:!0}))},u[13]=p,u[14]=m,u[15]=d.linkToken,u[16]=d.slug,u[17]=f,u[18]=l):l=u[18];let H=l;return u[19]!==j||u[20]!==H||
(741069);function i(e){return e.ipCountry}e.s(["f",0,function(){let e,s=(0,t.c)(3),a=(0,r.x)(i),o=!0===(0,n.M)("disable-connectors-russia");return s[0]!==o||s[1]!==a?(e=o&&a?.toUpperCase()==="RU",s[0]=o,s[1]=a,s[2]=e):e=s[2],!e}])},63201,e=>{"use strict";var t=e.i(107249),n=e.i(291967),r=e
)(),P=(0,I.y)(),B=(0,f.$)("md")&&!D,$=(0,d.c)(L);j[0]!==z||j[1]!==F||j[2]!==A||j[3]!==D?(e=(0,M.e)(z,{isDesktopApp:D,hasConnectors:F,hasOfflineModels:A}),j[0]=z,j[1]=F,j[2]=A,j[3]=D,j[4]=e):e=j[4];let U=e;j[5]!==R||j[6]!==U?(i=()=>{"connectors"===U&&R()},j[5]=R,j[6]=U,j[7]=i):i=j[7];let K=
)(e),authStatus:t}))]},n.buildFeaturedConnectorMenuItems=function(e,t,n){var r;let i=new Map((e??[]).map(e=>[e.slug,e.authStatus])),a=new Map((n??[]).map(e=>[e.slug,e]));return[...(r=s.map(([e,t])=>({slug:e,
),{disconnectGithub:y,isDisconnecting:S}=(0,eO.f)(),j=(0,ek.H)(),k=(0,eL.f)(),w=(0,N.r)("coding.configMenu"),E=(0,N.r)("connectors.row");_[0]!==k||_[1]!==j?(e=()=>{eN.analytics.capture({action:"coding_github_connect_clicked",params:{surface:"config_menu"}}),j.mutate(void 0,{onError:e=>(0,e
){if(!n){if("u"<typeof crypto||!crypto.getRandomValues)throw Error("crypto.getRandomValues() not supported. See https://github.com/uuidjs/uuid#getrandomvalues-not-supported");n=crypto.getRandomValues.bind(crypto)}return n(o)}},953276,(e,t,r)=>{"use strict";function n(e,t){return e<<t|e>>>3
){if(!t){if("u"<typeof crypto||!crypto.getRandomValues)throw Error("crypto.getRandomValues() not supported. See https://github.com/uuidjs/uuid#getrandomvalues-not-supported");t=crypto.getRandomValues.bind(crypto)}return t(r)}let o=[];for(let e=0;e<256;++e)o.push((e+256).toString(16).slice(
,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.getConnectorDescription=function(e,t){let n=t?.trim();return n||(r[e]??"Connect this app to use its tools in Agent chats.")};let r={airtable:"Build and query flexible datab
,0,p,"I",0,c,"L",0,h])},505280,e=>{"use strict";var t=e.i(696057);e.s(["W",0,function(e,n){t.analytics.capture({action:"connector_connect_completed",params:{slug:e,outcome:n}})},"w",0,function(e){t.analytics.capture({action:"connector_connect_started",params:{slug:e}})},"x",0,function(e){
,i[0]=e,i[1]=s,i[2]=t,i[3]=r):(t=i[2],r=i[3]),(0,p.useEffect)(t,r)}function ed(){let e,r,i,s,o,l=(0,n.c)(10),c=(0,h.r)("connectors.exploreDialog");return l[0]!==c?(e=c("title"),l[0]=c,l[1]=e):e=l[1],l[2]!==c?(r=c("description"),l[2]=c,l[3]=r):r=l[3],l[4]!==e||l[5]!==r?(i=(0,t.jsx)(a.p,{tit
,l[12]=s):(o=l[11],s=l[12]),(0,r.useEffect)(o,s),null}function S(e){let i,a,o,s,l,c,u=(0,n.c)(25),{link:d}=e,f=(0,h.r)("connectors.errors"),m=(0,v.c)(L),p=(0,v.c)(C),S=(0,v.c)(E),{mutateAsync:O}=(0,b.z)(),k=(0,r.useRef)(!1);u[0]!==p||u[1]!==m||u[2]!==S||u[3]!==d.linkToken||u[4]!==d.slug||u
,t){return e.length===t.length&&e.every((e,n)=>e===t[n])}Object.defineProperty(n,"__esModule",{value:!0}),n.MAX_ENABLED_CONNECTORS_PER_TURN=void 0,n.parseEnabledConnectorsState=function(e){let t="object"==typeof e&&null!==e?e:{};return{enabledSlugs:r(t.enabledSlugs),acknowledgedSlugs:r(t.a
.getConnectorDescription)(e),authStatus:t.get(e)??"disconnected"}}),...p(e,c).map(({slug:e,authStatus:t})=>({slug:e,displayName:h(e),description:(0,i.getConnectorDescription
.linkToken)},m={"https://ah-api-factory-usw2.factorymerge.com":"https://ah-cdn.factorymerge.com/initialize.js","https://connectors-api.factory.ai":"https://ah-cdn.factorymerge.com/initialize.js"},p=function(e){var t,n,a,l,p,g,_,h,y,b,v,A,S,x,T,E=i({},e),C=(n=(t={src:function(){if(null!=E&&
.useRef)(null);l[0]!==_||l[1]!==p||l[2]!==u?(e=()=>{let e=e=>{var t;if("object"!=typeof(t=e.data)||null===t||t.type!==N.CONNECTOR_AUTH_MESSAGE_TYPE)return;if(!(0,P.f)(e.origin)){A.current||(A.current=!0,(0,g.logBrowserError)("Connector auth message rejected for unexpected origin",void 0,{
0,ek.$)(),m=(0,eT.o)(tN),h=l||u;return r[0]!==d||r[1]!==c||r[2]!==o||r[3]!==m||r[4]!==i?(s=e=>{c?(o(i.prompt,e),m()):d("connector")},r[0]=d,r[1]=c,r[2]=o,r[3]=m,r[4]=i,r[5]=s):s=r[5],r[6]!==i||r[7]!==h||r[8]!==s?(a=(0,t.jsx)(tS,{suggestion:i,disabled:h,onClick:s}),r[6]=i,r[7]=h,r[8]=s,r[9
0,r.isFeaturedCodingGithubSlug)(e.slug);function eh(){let e,r,i,a,o,c,d,f,m,x,g,b=(0,n.c)(25),v=(0,h.r)("shell.settings.connectors"),[S,_]=(0,p.useState)("");return b[0]!==v?(e=v("searchLabel"),b[0]=v,b[1]=e):e=b[1],b[2]!==e?(r=(0,t.jsx)("span",{className:"sr-only",children:e}),b[2]=e,b[3]
5]=f):(d=I[24],f=I[25]),(0,j.useEffect)(d,f),I[26]!==G||I[27]!==P||I[28]!==B||I[29]!==A?(g=(0,M.e)(G,{isDesktopApp:A,hasConnectors:P,hasOfflineModels:B}),I[26]=G,I[27]=P,I[28]=B,I[29]=A,I[30]=g):g=I[30];let Q=g,[Y,Z]=(0,j.useState)(!1),ee=L&&D&&P,et=ee&&($===E.e||F&&!V&&"connectors"===Q);I
:e=u[0],e}e.s(["f",0,function(){let e,i,a,o=(0,n.c)(1);return(null===(i=(0,r.useRef)(null)).current&&(i.current=Symbol("connectors-runtime")),a=i.current,(0,r.useEffect)(()=>(F.push(a),W(),()=>{let e=F.indexOf(a);-1!==e&&(F.splice(e,1),W())}),[a]),(0,r.useSyncExternalStore)(q,()=>F[0]===a,
:r=s[3],s[4]!==e?(i=(0,t.jsx)(z.j,{section:"notifications",legacyTitle:e,children:r}),s[4]=e,s[5]=i):i=s[5],i},"SettingsConnectorsPane",0,ed,"SettingsNotificationsPane",0,el,"SettingsPage",0,function(){let e,r=(0,n.c)(6),s=(0,h.r)("shell.settings"),a=(0,z.A)(),o=(0,c.f)(),l=(0,er.Q)(),d=!0
:{...a(t),item:s}}))}],111923)},570031,e=>{"use strict";var t=e.i(664063);let s="/settings/offline-models",n="/settings/connectors",r={general:t.DESKTOP_SETTINGS_PATH,notifications:t.NOTIFICATION_SETTINGS_PATH,desktop:t.DESKTOP_SETTINGS_TAB_PATH,connectors:n,offlineModels:s},i=new Map([["g
>eQ.current?.click(),maxSizeLabel:e9("maxFileSize",{size:s.MAX_AGENT_UPLOAD_BYTES/1048576}),disabled:tj,isDragActive:eX,connectorsEnabled:U,openRequested:nT,onOpenRequestHandled:nP}),(0,t.jsx)(R.f,{value:"work"}),ti&&!th?(0,t.jsx)(T,{value:tu,onChange:tm,disabled:tj}):null]}),rightActions:
CLIENT_INTERACTION_FIELD]:e,clientPlatform:(0,r.clientPlatformFromUserAgent)(navigator.userAgent),...z.length>0?{enabledConnectors:z}:{},...ta?{modelId:ta}:{}})}),d(t.ok?"success":"error"),eu.Q.milestone(f,"create_response_headers"),n=eu.Q.startPhase(f,"create_json"),!t.ok){let e=await (0,
Item(n(e));if(null==r)return null;let i=JSON.parse(r);if("object"!=typeof i||null==i)return null;return(0,t.parseEnabledConnectorsState)(i)}catch{return null}}let i=(0,e.i(491117).$)((e,i)=>{let o=t=>{e(t);var r=i().userId,o={enabledSlugs:i().enabledSlugs,acknowledgedSlugs:i().acknowledged
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,r])},999387,e=>{"use strict";var r
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,t])},433849,e=>{"use strict";var t
Name:"@3xl:gap-4 flex flex-col gap-5",children:[r,d]}),u[12]=r,u[13]=d,u[14]=m):m=u[14],m}var M=e.i(985902);let E=[{id:"connectors",image:"/images/logged-out-homepage/showcase-tools-v2.webp",action:"connectApps",heading:"showcase.connectors.heading",description:"showcase.connectors.descrip
Please report this to https://github.com/markedjs/marked.`,e){let e="<p>An error occurred:</p><pre>"+dl(n.message+"",!0)+"</pre>";return t?Promise.resolve(e):e}if(t)return Promise.reject(n);throw n}}}
],c}function x(e){return{detail:e.detail,problem_type:e.problem_type??null}}function T(){}function E(e){return e.dismissConnectorOverlays}function C(e){return e.clearConnecting}function L(e){return e.clearPendingLink}function O(){let e,r,i=(0,n.c)(4),a=(0,v.c)(w);return 0===a.length?null:
],s[2]===Symbol.for("react.memo_cache_sentinel")?(r=(0,t.jsx)(ed,{}),s[2]=r):r=s[2],s[3]!==e?(i=(0,t.jsx)(z.j,{section:"connectors",legacyTitle:e,children:r}),s[3]=e,s[4]=i):i=s[4],i):null},"DesktopSettingsPage",0,function(){let e,r,i,s=(0,n.c)(7),a=(0,h.r)("shell.settings"),o=(0,z.A)(),l=
]=w,u[10]=o):o=u[10];let j=o;u[11]!==d.slug?(s=e=>{(0,g.logBrowserError)("Merge embedded Link validation error",void 0,{connector_slug:d.slug,connector_flow:"link_validation",connector_link_validation_errors:e.map(x)})},u[11]=d.slug,u[12]=s):s=u[12];let R=s;u[13]!==p||u[14]!==m||u[15]!==d
_PICK_COUNT=a.GETTING_STARTED_STEP_IDS=a.GETTING_STARTED_PICKABLE_STEP_IDS=void 0,a.pickGettingStartedSteps=function(e,{connectorsOff:t}){return a.GETTING_STARTED_PICKABLE_STEP_IDS.filter(a=>!e.includes(a)&&!(t&&"connect_tool"===a)).slice(0,a.GETTING_STARTED_PICK_COUNT)},a.gettingStartedCa
b,v,y,j,N,k,_,C,S,M,E,V,Z,K,W,$,J,Q,Y,ee,ea,eo,ei,en,el,er,es,ec,ed,em,eu,ex,eg,ep,eh,ef=(0,a.c)(62),{header:eb,hero:ev,connectorsEnabled:ew}=e,ey=void 0===ew||ew,ej=(0,c.r)("evaluation.loggedOutHomepage"),eN=(0,l.x)(),ek=(0,d.useRef)(null),e_=(0,d.useRef)(null),eC=(0,d.useRef)(null);G(eC,
connector_auth_reject_reason:"origin_mismatch",messageOrigin:e.origin}));return}let n="string"==typeof e.data.connectorSlug?e.data.connectorSlug:null;if(!0!==e.data.success){null!=n&&((0,g.logBrowserError)("Connector OAuth callback reported failure",void 0,{connector_slug:n,conne
dLabel=function(e){let t=f[e.slug];return t||h(e.slug,e.displayName)},n.buildViewAllConnectorsModalItems=function(e){let t=new Map((e??[]).map(e=>[e.slug,e.authStatus]));return[...l.map(([e,n])=>{let r=f[e]??n;return{slug:e,displayName:r,description:(0,i
eady:h,error:y}=p(t);l[5]!==y||l[6]!==f?(i=()=>{null!=y&&((0,g.logBrowserError)("Merge embedded Link failed to load",y,{connector_link_reject_reason:"script_load_failed",connector_link_error_type:y.type,connector_link_error_message:y.message||null,connector_link_error_filename:y.filename|
eneral","general"],["notifications","notifications"],["desktop","desktop"],["keyboard-shortcuts","desktop"],["connectors","connectors"],["offline-models","offlineModels"]]);e.s(["e",0,n,"a",0,s,"i",0,"settings-section","K",0,{general:"general",notifications:"notifications",deskto
ent){if(k.current=!0,m(d.linkToken),!e){(0,y.W)(d.slug,"exited"),p(d.slug),O().catch(T);return}S(),O().then(e=>{let t=e.connectors.some(e=>e.slug===d.slug&&"connected"===e.authStatus);(0,y.W)(d.slug,t?"connected":"failed")}).catch(()=>(0,y.W)(d.slug,"failed")).finally(()=>p(d.slug))}},u[0]
er(e=>"connected"===e.authStatus&&!t.has(e.slug)&&!u(e.slug)).sort((e,t)=>r(e.slug).localeCompare(r(t.slug)))}n.GENERIC_CONNECTOR_FALLBACK_ICON="mdi:connection";let f={google_drive:"Drive",google_docs:"Docs",google_calendar:"Calendar",google_slides:"Slides",google_sheets:"Sheets"}},333351
escription:"showcase.compare.description",cta:"showcase.compare.cta"}];function O(e){let o,i,n,l=(0,a.c)(7),{onAction:r,connectorsEnabled:d}=e,m=void 0===d||d,u=(0,c.r)("evaluation.loggedOutHomepage");return l[0]===Symbol.for("react.memo_cache_sentinel")?(o=(0,p.b)("showcase"),l[0]=o):o=l[
every(e=>n.utm[e]===f[e])&&n.clicks.join(",")===m.join(",")))return null;let v=null!=y&&(y===c.hostname.toLowerCase()||"accounts.google.com"===y||s.some(e=>y===e||y.endsWith(`.${e}`))),I=v&&g?.search.includes("__cf_chl_")===!0;if(v)if(I&&_)l="challenge_obscured";else{if(null!=n)return null;l=I?"cha
fflineModels?"offlineModels":null:"notifications"===e?"notifications":"desktop"===e?t.isDesktopApp?"desktop":"general":"connectors"===e&&t.hasConnectors?"connectors":"general"},"R",0,function(){let e=(0,n.f)(),t=(0,r.f)();return!!e&&(!t||"function"==typeof(0,o.$)()?.onOpenSettings)},"W",0,
formFromUserAgent)(navigator.userAgent),timezone:Intl.DateTimeFormat().resolvedOptions().timeZone,...z.length>0?{enabledConnectors:z}:{},...ta?{modelId:ta}:{},...ti&&"automatic"!==tu?{harnessId:tu}:{}})})}catch(e){throw c("error"),e}finally{u?.(s)}return c(s.ok?"success":"error"),eu.Q.mile
gth?{}:{has_connectors_enabled:!0,enabled_connector_count:e.length,enabled_connector_slugs:[...e]}}])},869505,e=>{"use strict";var t=e.i(753580);function n(e){return`agent-enabled-connectors:${e}`}function r(e){if(null==e)return null;try{let r=
href:M.NOTIFICATION_SETTINGS_ROUTE,icon:g.f},...j?[{id:"desktop",href:I.DESKTOP_SETTINGS_ROUTE,icon:b.f}]:[],...O?[{id:"connectors",href:k.e,icon:y.f}]:[],...T?[{id:"offlineModels",href:k.a,icon:v.f}]:[]].map(e=>u?(0,t.jsx)(a,{icon:e.icon,label:E(e.id),active:e.id===d,onClick:()=>u(e.id)},
i=o[12],i}function tw(e){let s,a,r,i,o,l,c,d,u,m,h,f,p=(0,n.c)(23),{onSelect:g,disabled:x}=e,b=void 0!==x&&x,_=(0,N.r)("connectors.promptSuggestions"),[y,S]=(0,k.useState)(!1),j=(0,tb.r)();p[0]!==j?(s=()=>{j()},a=[j],p[0]=j,p[1]=s,p[2]=a):(s=p[1],a=p[2]),(0,k.useEffect)(s,a),p[3]===Symbol.
int overflow-hidden rounded-xl border px-4 py-1",children:(0,t.jsx)(o.c,{showAppIconBadge:!0})}),r[0]=e):e=r[0],e}e.s(["ConnectorSettingsPage",0,function(){let e,r,i,s=(0,n.c)(5),a=(0,h.r)("shell.settings"),o=(0,z.A)(),l=(0,z.b)();return(ec(!1!==o&&(!0!==o||l)?null:F.SETTINGS_ROUTE),!0===o
ion h(){let e=await f(),t={mediation:"required",identity:{context:"signin",mode:"active",providers:[{configURL:"https://accounts.google.com/gsi/fedcm/config/active.json",clientId:"899073161779-tneq1jnh66s8kfvckhedkhp8kvkj8lnp.apps.googleusercontent.com",nonce:e.hashed,fields:["name","email","pictur
jsx)(N.f,{}),"notifications"===U&&(0,t.jsx)(S.SettingsNotificationsPane,{}),"desktop"===U&&(0,t.jsx)(C.L,{settings:P}),"connectors"===U&&(0,t.jsx)(S.SettingsConnectorsPane,{}),"offlineModels"===U&&(0,t.jsx)(k.SettingsOfflineModelsPane,{})]}):null,j[16]=P,j[17]=U,j[18]=h):h=j[18];let q=h;if
l!=N||t))return;p.F.setState({pickSent:!0});let i=[...h,...g];b({action:"picked",steps:(0,n.pickGettingStartedSteps)(i,{connectorsOff:!j})})},u[6]=N,u[7]=j,u[8]=k,u[9]=C,u[10]=b,u[11]=g,u[12]=h,u[13]=x,u[14]=c):c=u[14],u[15]!==N||u[16]!==j||u[17]!==k||u[18]!==_||u[19]!==C||u[20]!==b||u[21]
lation_report_opened","survey sent"]),I=new Set(["chat_input_started","composer_below_viewport","composer_mode_select","connector_prompt_clicked","edit_image_attach_result","edit_video_attach_result","homepage_cta_click","homepage_section_click","homepage_section_view","model_selected","m
lug}function z(e){return"connected"===e.authStatus}function D(e){return e.clearConnecting}function $(e){return e.dismissConnectorOverlays}function U(e){return e.hydrated}function B(e){return e.syncConnected}let F=[],G=new Set;function W(){for(let e of G)e()}function q(e){return G.add(e),(
ma,description:r.z.string()})},777062,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.GENERIC_CONNECTOR_FALLBACK_ICON=n.FEATURED_CONNECTOR_SLUGS=n.FEATURED_CODING_GITHUB_SLUG=void 0,n.isFeaturedCodingGithubSlug=u,n.getConnectorLabel=h,n.resolveConnectorExploreCar
nceof r}n.RunStatusUnavailableError=r},607925,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.CONNECTOR_AUTH_MESSAGE_TYPE=void 0,n.CONNECTOR_AUTH_MESSAGE_TYPE="connector-auth"},143189,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.terri
ncludes(t))];return i(s,e.acknowledgedSlugs)&&i(a,e.enabledSlugs)?e:{enabledSlugs:a,acknowledgedSlugs:s}},n.MAX_ENABLED_CONNECTORS_PER_TURN=50},627298,e=>{"use strict";var t=e.i(664063);e.s(["SETTINGS_ROUTE",()=>t.DESKTOP_SETTINGS_PATH])},976211,e=>{"use strict";var t=e.i(273127),n=e.i(950
none disabled:opacity-50";function tS(e){let s,a,r,i,o,l,c=(0,n.c)(17),{suggestion:d,disabled:u,onClick:m}=e,h=(0,N.r)("connectors.promptSuggestions");return c[0]===Symbol.for("react.memo_cache_sentinel")?(s=(0,v.c)(tm.c,tv),c[0]=s):s=c[0],c[1]!==m||c[2]!==d.id||c[3]!==d.slug?(a=e=>{(0,tg.
on"],["gmail","Gmail"],["linear","Linear"],["google_calendar","Google Calendar"]],o=new Set(s.map(([e])=>e));n.FEATURED_CONNECTOR_SLUGS=a.map(([e])=>e);let l=[...a,["google_slides","Google Slides"],["google_sheets","Google Sheets"],["dropbox","Dropbox"],["vercel","Vercel"],["supabase","Su
open}function tk(e){let s,a,r,i,o=(0,n.c)(13),{suggestion:l,onSelect:c,disabled:d}=e,u=l.slug;o[0]!==l.slug?(s=(0,tu.getConnectorLabel)(l.slug),o[0]=l.slug,o[1]=s):s=o[1],o[2]!==l.slug||o[3]!==s?(a={slug:u,displayName:s,description:"",authStatus:"disconnected"},o[2]=l.slug,o[3]=s,o[4]=a):
p:"desktop",connectors:"connectors",offlineModels:"offline-models"},"g",0,r,"j",0,function(e){return e===t.DESKTOP_SETTINGS_PATH||e.startsWith(`${t.DESKTOP_SETTINGS_PATH}/`)},"W",0,function(e){r
rubrics-v4":a(t.z.enum(["control","treatment-1"])),"agentic-rubrics-v5":a(t.z.enum(["control","treatment-1"])),"disable-connectors-russia":a(n.z.boolean())},i=o.z.object(l).parse({});e.s(["Q",0,i,"p",0,l,"k",0,function(e){return null!=e&&"control"!==e}])},109485,11518,e=>{"use strict";var 
stringify(o))}catch{}};return{enabledSlugs:[],acknowledgedSlugs:[],userId:null,hydrated:!1,overlayDismissNonce:0,dismissConnectorOverlays:()=>e({overlayDismissNonce:i().overlayDismissNonce+1}),connectingSlugs:[],markConnecting:t=>{i().connectingSlugs.includes(t)||e({connectingSlugs:[...i(
t.analytics.capture({action:"connector_disconnected",params:{slug:e}})},"R",0,function(){t.analytics.capture({action:"connector_explore_opened",params:{}})},"E",0,function(){t.analytics.capture({action:"connector_menu_opened",params:{}})},"m",0,function(e,n){t.analytics.capture({action:
tState({pendingComposerRequest:{path:m.o,from:P,action:{kind:"add_menu"}}}),H.push(m.o));return;case"connect_tool":Z?W("connectors"):H.push(o.e);return;case"leaderboard":F.includes(e)||D({action:"step_done",step:e}),H.push("/leaderboard");return}})(e),"data-step":e,"data-done":r,className:
tener("scroll",a),t.addEventListener("scrollend",o),t.scrollTo({top:0})},ep[2]=ek,ep[3]=eg):eg=ep[3],eg);ef[4]!==ey?(b={connectorsEnabled:ey},ef[4]=ey,ef[5]=b):b=ef[5];let eA=function(e,t){let o,i,n,r,s,c,m,u=(0,a.c)(28);u[0]!==t?(o=void 0===t?{}:t,u[0]=t,u[1]=o):o=u[1];let{connectorsEnabl
tion",cta:"showcase.connectors.cta"},{id:"models",image:"/images/logged-out-homepage/showcase-models.webp",action:"seeModels",heading:"showcase.models.heading",description:"showcase.models.d
window.location.search).get("settings"))??(0,E.W)(W);if(null===e)return void H(null);let t=(0,M.e)(e,{isDesktopApp:A,hasConnectors:P,hasOfflineModels:B});if(q(),null===t)return;let n=E.g[t];$!==n&&U.push(n)},f=[G,q,P,L,B,A,F,V,$,U,H,W],I[12]=G,I[13]=q,I[14]=P,I[15]=L,I[16]=B,I[17]=A,I[18]=
x-col",children:[(0,t.jsx)(ea.f,{}),U?(0,t.jsx)(tE.f,{}):null,e2?(0,t.jsx)(er.f,{header:(0,t.jsx)(em.f,{inHomepage:!0}),connectorsEnabled:U,hero:nz}):(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)("div",{className:"md:absolute md:inset-x-0 md:top-0 md:z-20",children:(0,t.jsx)(em.f,{inHomepage:
|null,connector_link_browser_online:"u"<typeof navigator?null:navigator.onLine}),f())},a=[y,f],l[5]=y,l[6]=f,l[7]=i,l[8]=a):(i=l[7],a=l[8]),(0,r.useEffect)(i,a);let b=(0,r.use
```

## Connector hand-off / window.open references
```text
;eZ(async()=>{let t,n=()=>{};eu.Q.milestone(f,"create_request_started");let d=eu.Q.startPhase(f,"create_request"),u=eu.Q.sendTiming(f);try{if(t=await (0,t7.f)("/api/coding-agent/sessions",{method:"POST",headers:{"Content-Type":"application/json"},credentials:"same-origin",body:JSON.stringify({repoId:eR,repoOwner:l,repoName:c,baseBranch:tf,message:b,...x.length>0?{uploa
ailed to open",t,{flow:e?.type??"home",status:t instanceof j.P?t.status:void 0}),u(!0),s(null)}},i[0]=e):e=i[0];let m=e,p=(0,c.d)();i[1]!==p?(t=async()=>{let e=window.open("about:blank","_blank");e&&(e.opener=null),s("home"),u(!1);try{let t=await (0,E.e)();if(e){let n;e.location.href=t,ed?.(),n=()=>{(()=>{p.fetchQuery({...(0,E.Q)({fresh:!0}),staleTime:0}).catch(em)})()
ogle/popup-complete","D",0,function(){let e=Math.max(0,window.screenX+(window.outerWidth-500)/2),t=Math.max(0,window.screenY+(window.outerHeight-650)/2);return window.open("about:blank","arena-google-sign-in",`popup,width=500,height=650,left=${e},top=${t}`)},"E",0,function(e){return new Promise(t=>{let r=new BroadcastChannel("arena-google-sign-in-popup"),n=()=>{clearIn
tor.commands.extendMarkRange(t.type.name)),t.openOnClick){var s,l;let n=oC(e.state,t.type.name),r=null!=(s=i.href)?s:n.href,a=null!=(l=i.target)?l:n.target;r&&(window.open(r,a),o=!0)}return o}}}))),this.options.linkOnPaste&&r.push((n={editor:this.editor,defaultProtocol:this.options.defaultProtocol,type:this.type,shouldAutoLink:this.options.shouldAutoLink},new e4({key:n
scripts discovered: 60, fetched: 60
```

## First-party API route literals
```text
"/api/"
"/api/bug-reports"
"/api/bug-reports/desktop"
"/api/coding-agent/sessions"
"/api/early_access_features/?token="
"/api/me"
"/api/product_tours/?token="
"/api/surveys/?token="
"/api/web_experiments/?token="
"/auth/"
"/images/cta/arena-api-ga.webp"
"/images/cta/arena-api.webp"
"/images/logged-out-homepage/more-api-background.webp"
"/images/logged-out-homepage/more-api-lockup.svg"
"/nextjs-api"
"/nextjs-api/"
"/nextjs-api/auto-modality"
"/nextjs-api/autoeval/release-banner"
"/nextjs-api/bootstrap-user"
"/nextjs-api/desktop/min-version"
"/nextjs-api/resend-verification"
"/nextjs-api/reset-password/change"
"/nextjs-api/reset-password/confirm"
"/nextjs-api/reset-password/request"
"/nextjs-api/sign-in/email"
"/nextjs-api/sign-in/google/one-tap"
"/nextjs-api/sign-in/google/popup-complete"
"/nextjs-api/sign-up/magic-link"
"/nextjs-api/sign-up/recaptcha"
"/nextjs-api/stream/create-chat"
"/nextjs-api/stream/create-evaluation"
"/settings/connectors"
"/videos/cta/arena-api-ga.mp4"
```
