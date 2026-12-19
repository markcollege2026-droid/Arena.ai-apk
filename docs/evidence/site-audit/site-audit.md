# Live site audit

Run: https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/50487452938
UTC: 2026-12-19 12:30:27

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
| oauth-google | 200 | https://accounts.google.com/o/oauth2/v2/auth?response_type=code&client_id=example.invalid&redirect_uri=https%3A%2F%2Farena.ai%2F | https://accounts.google.com/signin/oauth/error?authError=Cg9pbnZhbGlkX3JlcXVlc3QSIU1pc3NpbmcgcmVxdWlyZWQgcGFyYW1ldGVyOiBzY29wZRo3aHR0cHM6Ly9kZXZlbG9wZXJzLmdvb2dsZS5jb20vaWRlbnRpdHkvcHJvdG9jb2xzL29hdXRoMiCQAw&flowName=GeneralOAuthFlow&client_id=example.invalid&as=S1377160587%3A1797683380800677&aes=AYsA2T1t8YatoJsXRk2psKE3xII0 |
| oauth-github | 200 | https://github.com/login/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://github.com/login?client_id=example&return_to=%2Flogin%2Foauth%2Fauthorize%3Fclient_id%3Dexample%26redirect_uri%3Dhttps%253A%252F%252Farena.ai%252F%26response_type%3Dcode |
| oauth-notion | 200 | https://api.notion.com/v1/oauth/authorize?owner=user&response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://app.notion.com/install-integration?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F&owner=user |
| oauth-linear | 200 | https://linear.app/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://linear.app/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F |
| oauth-supabase | 400 | https://api.supabase.com/v1/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://api.supabase.com/v1/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F |
| oauth-vercel | 200 | https://vercel.com/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://vercel.com/oauth/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F |
| oauth-dropbox | 200 | https://www.dropbox.com/oauth2/authorize?response_type=code&client_id=example&redirect_uri=https%3A%2F%2Farena.ai%2F | https://www.dropbox.com/oauth2/authorize_error?client_id=example&error_detail=Invalid+client_id%3A+%22example%22.&error_name=unknown_client_id |
| link-jobs | 200 | https://jobs.ashbyhq.com/arena | https://jobs.ashbyhq.com/arena |
| link-discord | 200 | https://discord.com/invite/LMArena | https://discord.com/invite/LMArena |
| link-youtube | 429 | https://www.youtube.com/watch?v=79sSH0Y8FA4 | https://www.google.com/sorry/index?continue=https://www.youtube.com/watch%3Fv%3D79sSH0Y8FA4&q=EgQDKp2qGLbxmdkGIjA7ZSSgChNTO5eGUf0byTgokkkDxMs9GV7E6jAiF_APgYE1f10qbbrYmqdcqf7oYTUyAnJSWgFDYPOEiMW4w5ukLQ |
| link-x | 200 | https://x.com/arena | https://x.com/arena |

## Script references to OAuth/connector hosts
```text
 items-center gap-1",children:[g,w]}),R[13]=g,R[14]=w,R[15]=v):v=R[15],R[16]!==F.description||R[17]!==F.slug?(C=(0,i.getConnectorDescription)(F.slug,F.description),R[16]=F.description,R[17]=F.slug,R[18]=C):C=R[18],R[19]!==C?(N=(0,t.jsx)("p",{lang:"en",className:"text-text-tertiary body-xs
 tx:if(ei)return(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)(D.f,{}),(0,t.jsx)(A.f,{header:(0,t.jsx)(T.f,{inHomepage:!0}),connectorsEnabled:E,hero:(0,t.jsx)(tc,{evaluationFormProps:ef,textAreaRef:b,fileInputRef:S,layout:"homepageHero"})})]});return(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)(D
!0,i&&l("failed")}))}let u=setTimeout(()=>{i=!0,r||l(s())},3e5);Q=a,window.addEventListener("focus",c)}(e,async()=>{let{connectors:t}=await _.mutateAsync();return t.some(t=>t.slug===e&&"connected"===t.authStatus)})},p[0]=v,p[1]=P,p[2]=w,p[3]=C,p[4]=_,p[5]=S,p[6]=k,p[7]=e):e=p[7],p[8]!==v||
!==eI?($=(0,t.jsx)(x.f,{onAction:eI}),ef[39]=eI,ef[40]=$):$=ef[40],ef[41]!==ey||ef[42]!==eT?(J=(0,t.jsx)(O,{onAction:eT,connectorsEnabled:ey}),ef[41]=ey,ef[42]=eT,ef[43]=J):J=ef[43],ef[44]!==eM?(Q=(0,t.jsx)(m.f,{onExampleOpen:(e,t)=>eM("community",e,t),onJoinCommunityClick:()=>eM("communit
"connector_prompt_clicked",params:{prompt_id:e,connector_slug:n,source:"landing"}})},"N",0,function(e,n){t.analytics.capture({action:"connector_toggled",params:{slug:e,enabled:n}})},"D",0,function(e){return 0===e.len
(741069);function i(e){return e.ipCountry}e.s(["f",0,function(){let e,s=(0,t.c)(3),a=(0,r.x)(i),o=!0===(0,n.M)("disable-connectors-russia");return s[0]!==o||s[1]!==a?(e=o&&a?.toUpperCase()==="RU",s[0]=o,s[1]=a,s[2]=e):e=s[2],!e}])},63201,e=>{"use strict";var t=e.i(107249),n=e.i(291967),r=e
(_)return(0,t.jsx)(_,{width:k,height:k,className:(0,a.c)("overflow-visible",E),"aria-hidden":!0});let O=r.f,R=i.GENERIC_CONNECTOR_FALLBACK_ICON,F=(0,a.c)("text-text-tertiary opacity-70",E);return v[10]!==O||v[11]!==k||v[12]!==R||v[13]!==F?(w=(0,t.jsx)(O,{icon:R,width:k,height:k,className:
)(),P=(0,I.y)(),B=(0,f.$)("md")&&!D,$=(0,d.c)(L);j[0]!==z||j[1]!==F||j[2]!==A||j[3]!==D?(e=(0,M.e)(z,{isDesktopApp:D,hasConnectors:F,hasOfflineModels:A}),j[0]=z,j[1]=F,j[2]=A,j[3]=D,j[4]=e):e=j[4];let U=e;j[5]!==R||j[6]!==U?(i=()=>{"connectors"===U&&R()},j[5]=R,j[6]=U,j[7]=i):i=j[7];let K=
)(8),s=(0,o.d)(),l=(0,g.x)(H);return a[0]!==s||a[1]!==l?(e=e=>{E(l,e.connectors),s.setQueryData([..._,l],e)},a[0]=s,a[1]=l,a[2]=e):e=a[2],a[3]!==s?(n=async()=>{await s.invalidateQueries({queryKey:_})},a[3]=s,a[4]=n):n=a[4],a[5]!==e||a[6]!=
)(e),authStatus:t}))]},n.buildFeaturedConnectorMenuItems=function(e,t,n){var r;let i=new Map((e??[]).map(e=>[e.slug,e.authStatus])),a=new Map((n??[]).map(e=>[e.slug,e]));return[...(r=s.map(([e,t])=>({slug:e,
)(p,m,b);v[2]!==j||v[3]!==P?(u=()=>{j||P||(f?Promise.resolve():h??=e.A(774349).then(e=>{for(let t of(f=e.getThemedThesvgConnectorIcon,g))t()},e=>{h=null,(0,o.logBrowserWarn)("ConnectorIcon: failed to load connector icon marks",{error:String(e)})}))},y=[j,P],v[2]=j,v[3]=P,v[4]=u,v[5]=y):(u
),b=e.i(880932),y=e.i(239071),x=e.i(20403),w=e.i(395458),v=e.i(685818),C=e.i(248455),N=e.i(505280);function S(e){return`connector-status:${e}`}function k(e){var t;return"object"!=typeof e||null==e||"string"!=typeof e.slug?null:"string"!=typeof e.authStatus||"connected"!==(t=e.authStatus)&
),{disconnectGithub:y,isDisconnecting:S}=(0,eO.f)(),j=(0,ek.H)(),k=(0,eL.f)(),w=(0,N.r)("coding.configMenu"),E=(0,N.r)("connectors.row");_[0]!==k||_[1]!==j?(e=()=>{eN.analytics.capture({action:"coding_github_connect_clicked",params:{surface:"config_menu"}}),j.mutate(void 0,{onError:e=>(0,e
):u=d[17],u},"l",0,function(e){let t,r,o,a,h,g,p,m,b,y=(0,n.c)(40),{slug:x}=e;y[0]!==e.displayName||y[1]!==x?(t=(0,i.getConnectorLabel)(x,e.displayName),y[0]=e.displayName,y[1]=x,y[2]=t):t=y[2];let w=t,v=(0,l.t)(),C=v.data;y[3]!==e.authStatus||y[4]!==x||y[5]!==C?(r=null==C?e.authStatus:C.
){if(!n){if("u"<typeof crypto||!crypto.getRandomValues)throw Error("crypto.getRandomValues() not supported. See https://github.com/uuidjs/uuid#getrandomvalues-not-supported");n=crypto.getRandomValues.bind(crypto)}return n(o)}},953276,(e,t,r)=>{"use strict";function n(e,t){return e<<t|e>>>3
,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.getConnectorDescription=function(e,t){let n=t?.trim();return n||(r[e]??"Connect this app to use its tools in Agent chats.")};let r={airtable:"Build and query flexible datab
,0,p,"I",0,c,"L",0,h])},505280,e=>{"use strict";var t=e.i(696057);e.s(["W",0,function(e,n){t.analytics.capture({action:"connector_connect_completed",params:{slug:e,outcome:n}})},"w",0,function(e){t.analytics.capture({action:"connector_connect_started",params:{slug:e}})},"x",0,function(e){
,i[0]=e,i[1]=s,i[2]=t,i[3]=r):(t=i[2],r=i[3]),(0,p.useEffect)(t,r)}function ed(){let e,r,i,s,o,l=(0,n.c)(10),c=(0,h.r)("connectors.exploreDialog");return l[0]!==c?(e=c("title"),l[0]=c,l[1]=e):e=l[1],l[2]!==c?(r=c("description"),l[2]=c,l[3]=r):r=l[3],l[4]!==e||l[5]!==r?(i=(0,t.jsx)(a.p,{tit
,shellClassName:B,children:e}),R[31]=$,R[32]=B,R[33]=e,R[34]=n):n=R[34],n}R[35]!==$||R[36]!==M?(e=M("row.connectLabel",{connector:$}),R[35]=$,R[36]=M,R[37]=e):e=R[37];let a=D.isConnecting,l=D.isMintingLink,c=D.handleConnect;return R[38]!==B?(n=(0,u.c)(B,"cursor-pointer disabled:cursor-not
,t){return e.length===t.length&&e.every((e,n)=>e===t[n])}Object.defineProperty(n,"__esModule",{value:!0}),n.MAX_ENABLED_CONNECTORS_PER_TURN=void 0,n.parseEnabledConnectorsState=function(e){let t="object"==typeof e&&null!==e?e:{};return{enabledSlugs:r(t.enabledSlugs),acknowledgedSlugs:r(t.a
.getConnectorDescription)(e),authStatus:t.get(e)??"disconnected"}}),...p(e,c).map(({slug:e,authStatus:t})=>({slug:e,displayName:h(e),description:(0,i.getConnectorDescription
0,ek.$)(),m=(0,eT.o)(tN),h=l||u;return r[0]!==d||r[1]!==c||r[2]!==o||r[3]!==m||r[4]!==i?(s=e=>{c?(o(i.prompt,e),m()):d("connector")},r[0]=d,r[1]=c,r[2]=o,r[3]=m,r[4]=i,r[5]=s):s=r[5],r[6]!==i||r[7]!==h||r[8]!==s?(a=(0,t.jsx)(tS,{suggestion:i,disabled:h,onClick:s}),r[6]=i,r[7]=h,r[8]=s,r[9
0,o.d)(),l=(0,m.r)("connectors.errors"),c=(0,m.r)("shell.deploymentRefresh");return a[0]!==l||a[1]!==c?(e=(e,t)=>{if(e instanceof d.r){(0,d.m)(),b.c.info(c("message"));return}(0,u.logBrowser
0,r.isFeaturedCodingGithubSlug)(e.slug);function eh(){let e,r,i,a,o,c,d,f,m,x,g,b=(0,n.c)(25),v=(0,h.r)("shell.settings.connectors"),[S,_]=(0,p.useState)("");return b[0]!==v?(e=v("searchLabel"),b[0]=v,b[1]=e):e=b[1],b[2]!==e?(r=(0,t.jsx)("span",{className:"sr-only",children:e}),b[2]=e,b[3]
5);function s(e){return e.close}function l(e){return e.open}function c(e){return e.isOpen}function u(e){return e.dismissConnectorOverlays}e.s(["f",0,function(e){let d,f,h,g,p=(0,t.c)(18);p[0]!==e?(d=void 0===e?{}:e,p[0]=e,p[1]=d):d=p[1];let{sessionSurface:m}=d,b=void 0!==m&&m,y=(0,i.A)(),
5]=f):(d=I[24],f=I[25]),(0,j.useEffect)(d,f),I[26]!==G||I[27]!==P||I[28]!==B||I[29]!==A?(g=(0,M.e)(G,{isDesktopApp:A,hasConnectors:P,hasOfflineModels:B}),I[26]=G,I[27]=P,I[28]=B,I[29]=A,I[30]=g):g=I[30];let Q=g,[Y,Z]=(0,j.useState)(!1),ee=L&&D&&P,et=ee&&($===E.e||F&&!V&&"connectors"===Q);I
:N}=(0,r.f)(),S=(0,a.c)(u),k=(0,o.o)(c),E=(0,o.o)(l),j=(0,o.o)(s);p[2]!==w||p[3]!==S||p[4]!==b?(f=()=>{S(),w(b?"session_connector":"connector")},p[2]=w,p[3]=S,p[4]=b,p[5]=f):f=p[5];let P=f;return p[6]!==j||p[7]!==k||p[8]!==E?(h=()=>k?j():E(),p[6]=j,p[7]=k,p[8]=E,p[9]=h):h=p[9],p[10]!==x||
:O}),F=x.z.object({connectors:v.z.array(R)}),I=x.z.object({slug:w.z.string(),displayName:w.z.string(),description:w.z.string(),logoUrl:w.z.string().url().optional(),authStatus:O}),T=x.z.obj
:h,noResults:g}=e,p=void 0===d?"row":d,m=void 0===f?"":f,b=(0,v.t)();if(c[0]!==h||c[1]!==b.data){let e=(0,r.buildViewAllConnectorsModalItems)(b.data);o=h?e.filter(h):e,c[0]=h,c[1]=b.data,c[2]=o}else o=c[2];let y=o;if(c[3]!==y||c[4]!==m){let e;a=""===(e=m.trim().toLowerCase())?[...y]:y.filt
:r=s[3],s[4]!==e?(i=(0,t.jsx)(z.j,{section:"notifications",legacyTitle:e,children:r}),s[4]=e,s[5]=i):i=s[5],i},"SettingsConnectorsPane",0,ed,"SettingsNotificationsPane",0,el,"SettingsPage",0,function(){let e,r=(0,n.c)(6),s=(0,h.r)("shell.settings"),a=(0,z.A)(),o=(0,c.f)(),l=(0,er.Q)(),d=!0
:{...a(t),item:s}}))}],111923)},570031,e=>{"use strict";var t=e.i(664063);let s="/settings/offline-models",n="/settings/connectors",r={general:t.DESKTOP_SETTINGS_PATH,notifications:t.NOTIFICATION_SETTINGS_PATH,desktop:t.DESKTOP_SETTINGS_TAB_PATH,connectors:n,offlineModels:s},i=new Map([["g
;w(e);let{authUrl:n,linkToken:r}=await q(`/api/connectors/${encodeURIComponent(e)}/link-token`,A,{method:"POST"});if(!P)return void C({slug:e,linkToken:r});let i=await (t=(0,f.$)(),"function"!=typeof t?.onExternalOpen
=(0,j.c)(J),v=(0,j.c)(V),C=(0,j.c)(W),S=(0,m.r)("connectors.errors"),k=(0,m.r)("connectors.desktopConnect"),E=(0,m.r)("shell.deploymentRefresh"),P=(0,l.f)(),_=K();p[0]!==v||p[1]!==P||p[2]!==w||p[3]!==C||p[4]!==_||p[5]!==S||p[6]!==k?(e=async e=>{let t
==F.slug?(a=(0,r.isFeaturedCodingGithubSlug)(F.slug),R[2]=F.slug,R[3]=a):a=R[3];let G=a,D=G?z:q,$=G?z.label:(0,r.resolveConnectorExploreCardLabel)(F),K=G&&A,M=(0,f.r)("connectors"),U=G?null:(0,t.jsx)("button",{type:"button","aria-label":M("row.reconnectLabel",{connector:$}),disabled:q.isD
>e.connectors})),a[0]=l,a[1]=r;else r=a[1];return a[2]!==c||a[3]!==r?(o={...r,enabled:c},a[2]=c,a[3]=r,a[4]=o):o=a[4],(0,i.f)(o)},"V",0,function(){let e,n,i,a=(0,t.c)(8),s=(
>eQ.current?.click(),maxSizeLabel:e9("maxFileSize",{size:s.MAX_AGENT_UPLOAD_BYTES/1048576}),disabled:tj,isDragActive:eX,connectorsEnabled:U,openRequested:nT,onOpenRequestHandled:nP}),(0,t.jsx)(R.f,{value:"work"}),ti&&!th?(0,t.jsx)(T,{value:tu,onChange:tm,disabled:tj}):null]}),rightActions:
CLIENT_INTERACTION_FIELD]:e,clientPlatform:(0,r.clientPlatformFromUserAgent)(navigator.userAgent),...z.length>0?{enabledConnectors:z}:{},...ta?{modelId:ta}:{}})}),d(t.ok?"success":"error"),eu.Q.milestone(f,"create_response_headers"),n=eu.Q.startPhase(f,"create_json"),!t.ok){let e=await (0,
Error)("Connector disconnect failed",e,{connector_slug:t,connector_flow:"disconnect"}),(0,h.f)(l("disconnectFailed"))},a[0]=l,a[1]=c,a[2]=e):e=a[2],a[3]!==s?(n=async()=>{await s.invalidateQueries({queryKey:_})},a[3]=s,a[4]=n):
Item(n(e));if(null==r)return null;let i=JSON.parse(r);if("object"!=typeof i||null==i)return null;return(0,t.parseEnabledConnectorsState)(i)}catch{return null}}let i=(0,e.i(491117).$)((e,i)=>{let o=t=>{e(t);var r=i().userId,o={enabledSlugs:i().enabledSlugs,acknowledgedSlugs:i().acknowledged
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,r])},999387,e=>{"use strict";var r
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,t])},433849,e=>{"use strict";var t
Name:"@3xl:gap-4 flex flex-col gap-5",children:[r,d]}),u[12]=r,u[13]=d,u[14]=m):m=u[14],m}var M=e.i(985902);let E=[{id:"connectors",image:"/images/logged-out-homepage/showcase-tools-v2.webp",action:"connectApps",heading:"showcase.connectors.heading",description:"showcase.connectors.descrip
Please report this to https://github.com/markedjs/marked.`,e){let e="<p>An error occurred:</p><pre>"+dl(n.message+"",!0)+"</pre>";return t?Promise.resolve(e):e}if(t)return Promise.reject(n);throw n}}}
],s[2]===Symbol.for("react.memo_cache_sentinel")?(r=(0,t.jsx)(ed,{}),s[2]=r):r=s[2],s[3]!==e?(i=(0,t.jsx)(z.j,{section:"connectors",legacyTitle:e,children:r}),s[3]=e,s[4]=i):i=s[4],i):null},"DesktopSettingsPage",0,function(){let e,r,i,s=(0,n.c)(7),a=(0,h.r)("shell.settings"),o=(0,z.A)(),l=
_PICK_COUNT=a.GETTING_STARTED_STEP_IDS=a.GETTING_STARTED_PICKABLE_STEP_IDS=void 0,a.pickGettingStartedSteps=function(e,{connectorsOff:t}){return a.GETTING_STARTED_PICKABLE_STEP_IDS.filter(a=>!e.includes(a)&&!(t&&"connect_tool"===a)).slice(0,a.GETTING_STARTED_PICK_COUNT)},a.gettingStartedCa
b,v,y,j,N,k,_,C,S,M,E,V,Z,K,W,$,J,Q,Y,ee,ea,eo,ei,en,el,er,es,ec,ed,em,eu,ex,eg,ep,eh,ef=(0,a.c)(62),{header:eb,hero:ev,connectorsEnabled:ew}=e,ey=void 0===ew||ew,ej=(0,c.r)("evaluation.loggedOutHomepage"),eN=(0,l.x)(),ek=(0,d.useRef)(null),e_=(0,d.useRef)(null),eC=(0,d.useRef)(null);G(eC,
ctor_flow:"desktop_browser_open"}),(0,N.W)(e,"failed"),(0,h.f)(S("connectFailed"));return}(0,u.logBrowserInfo)("Connector connect opened Merge in the default browser from the desktop app",{connector_slug:e}),b.c.info(k("openedTitle"),{description:k("openedDescription")}),function(
dLabel=function(e){let t=f[e.slug];return t||h(e.slug,e.displayName)},n.buildViewAllConnectorsModalItems=function(e){let t=new Map((e??[]).map(e=>[e.slug,e.authStatus]));return[...l.map(([e,n])=>{let r=f[e]??n;return{slug:e,displayName:r,description:(0,i
e,onSettled:n,onError:M},a[5]=e,a[6]=n,a[7]=i):i=a[7],(0,r.f)(i)}function M(e){e instanceof d.r||(0,u.logBrowserError)("Connector account sync failed",e,{connector_flow:"sync_accounts"})}function U(){return q("/api/connectors/sync",F,{method:"POST"})}function H(e){return e.userId}let Q=nu
ect({connectors:v.z.array(I)}),A=x.z.object({authUrl:w.z.string().url(),linkToken:w.z.string().min(1)}),L=x.z.object({success:C.z.literal(!0)});class B extends Error{construct
eneral","general"],["notifications","notifications"],["desktop","desktop"],["keyboard-shortcuts","desktop"],["connectors","connectors"],["offline-models","offlineModels"]]);e.s(["e",0,n,"a",0,s,"i",0,"settings-section","K",0,{general:"general",notifications:"notifications",deskto
er(e=>"connected"===e.authStatus&&!t.has(e.slug)&&!u(e.slug)).sort((e,t)=>r(e.slug).localeCompare(r(t.slug)))}n.GENERIC_CONNECTOR_FALLBACK_ICON="mdi:connection";let f={google_drive:"Drive",google_docs:"Docs",google_calendar:"Calendar",google_slides:"Slides",google_sheets:"Sheets"}},333351
er(t=>`${(0,r.resolveConnectorExploreCardLabel)(t)} ${(0,i.getConnectorDescription)(t.slug,t.description)}`.toLowerCase().includes(e)),c[3]=y,c[4]=m,c[5]=a}else a=c[5];let x=a;if(0===x.length&&y.length>0&&null!=g){let e;return c[6]
escription:"showcase.compare.description",cta:"showcase.compare.cta"}];function O(e){let o,i,n,l=(0,a.c)(7),{onAction:r,connectorsEnabled:d}=e,m=void 0===d||d,u=(0,c.r)("evaluation.loggedOutHomepage");return l[0]===Symbol.for("react.memo_cache_sentinel")?(o=(0,p.b)("showcase"),l[0]=o):o=l[
every(e=>n.utm[e]===f[e])&&n.clicks.join(",")===m.join(",")))return null;let v=null!=y&&(y===c.hostname.toLowerCase()||"accounts.google.com"===y||s.some(e=>y===e||y.endsWith(`.${e}`))),I=v&&g?.search.includes("__cf_chl_")===!0;if(v)if(I&&_)l="challenge_obscured";else{if(null!=n)return null;l=I?"cha
ex w-full flex-col items-start gap-4 p-4";function k(e){let r,i,a,s,l,c,u,d=(0,n.c)(16),{sessionSurface:h}=e,g=(0,f.r)("connectors.exploreDialog");return d[0]!==g?(r=g("title"),d[0]=g,d[1]=r):r=d[1],d[2]!==r?(i=(0,t.jsx)(o.F,{className:"text-text-primary body-lg w-full overflow-hidden trun
e}`);return i.data}function z(e){return e.userId}let G=e=>(0,p.P)((0,n.f)({queryKey:[P,"catalog",e],queryFn:()=>q("/api/connectors",T),staleTime:3e5,refetchOnWindowFocus:!0,select:e=>e.connectors}));function D(e){return e.userId}function $(e){return e.userId}function K(){let e,n,i,a=(0,t.c
fflineModels?"offlineModels":null:"notifications"===e?"notifications":"desktop"===e?t.isDesktopApp?"desktop":"general":"connectors"===e&&t.hasConnectors?"connectors":"general"},"R",0,function(){let e=(0,n.f)(),t=(0,r.f)();return!!e&&(!t||"function"==typeof(0,o.$)()?.onOpenSettings)},"W",0,
formFromUserAgent)(navigator.userAgent),timezone:Intl.DateTimeFormat().resolvedOptions().timeZone,...z.length>0?{enabledConnectors:z}:{},...ta?{modelId:ta}:{},...ti&&"automatic"!==tu?{harnessId:tu}:{}})})}catch(e){throw c("error"),e}finally{u?.(s)}return c(s.ok?"success":"error"),eu.Q.mile
gth?{}:{has_connectors_enabled:!0,enabled_connector_count:e.length,enabled_connector_slugs:[...e]}}])},869505,e=>{"use strict";var t=e.i(753580);function n(e){return`agent-enabled-connectors:${e}`}function r(e){if(null==e)return null;try{let r=
href:M.NOTIFICATION_SETTINGS_ROUTE,icon:g.f},...j?[{id:"desktop",href:I.DESKTOP_SETTINGS_ROUTE,icon:b.f}]:[],...O?[{id:"connectors",href:k.e,icon:y.f}]:[],...T?[{id:"offlineModels",href:k.a,icon:v.f}]:[]].map(e=>u?(0,t.jsx)(a,{icon:e.icon,label:E(e.id),active:e.id===d,onClick:()=>u(e.id)},
i(461226),n=e.i(290155),r=e.i(130113);e.s(["f",0,function(){let e,i=(0,t.c)(3),{isCodingSession:o}=(0,n.F)(),a=(0,r.r)("connectors.github");return i[0]!==o||i[1]!==a?(e=a(o?"lockedInCodingSession":"lockedOutsideCodingSession"),i[0]=o,i[1]=a,i[2]=e):e=i[2],e}])},488309,77700,726021,e=>{"use
i=o[12],i}function tw(e){let s,a,r,i,o,l,c,d,u,m,h,f,p=(0,n.c)(23),{onSelect:g,disabled:x}=e,b=void 0!==x&&x,_=(0,N.r)("connectors.promptSuggestions"),[y,S]=(0,k.useState)(!1),j=(0,tb.r)();p[0]!==j?(s=()=>{j()},a=[j],p[0]=j,p[1]=s,p[2]=a):(s=p[1],a=p[2]),(0,k.useEffect)(s,a),p[3]===Symbol.
int overflow-hidden rounded-xl border px-4 py-1",children:(0,t.jsx)(o.c,{showAppIconBadge:!0})}),r[0]=e):e=r[0],e}e.s(["ConnectorSettingsPage",0,function(){let e,r,i,s=(0,n.c)(5),a=(0,h.r)("shell.settings"),o=(0,z.A)(),l=(0,z.b)();return(ec(!1!==o&&(!0!==o||l)?null:F.SETTINGS_ROUTE),!0===o
ion h(){let e=await f(),t={mediation:"required",identity:{context:"signin",mode:"active",providers:[{configURL:"https://accounts.google.com/gsi/fedcm/config/active.json",clientId:"899073161779-tneq1jnh66s8kfvckhedkhp8kvkj8lnp.apps.googleusercontent.com",nonce:e.hashed,fields:["name","email","pictur
ise(e=>{let r=t.onExternalOpenResult?.(t=>{r?.(),e(t)});window.location.assign(n)}));if(v(e),!i){(0,u.logBrowserError)("Connector connect could not open Merge in the default browser from the desktop app",new B("The desktop shell could not open the default browser"),{connector_slug:e,conne
jsx)(N.f,{}),"notifications"===U&&(0,t.jsx)(S.SettingsNotificationsPane,{}),"desktop"===U&&(0,t.jsx)(C.L,{settings:P}),"connectors"===U&&(0,t.jsx)(S.SettingsConnectorsPane,{}),"offlineModels"===U&&(0,t.jsx)(k.SettingsOfflineModelsPane,{})]}):null,j[16]=P,j[17]=U,j[18]=h):h=j[18];let q=h;if
l!=N||t))return;p.F.setState({pickSent:!0});let i=[...h,...g];b({action:"picked",steps:(0,n.pickGettingStartedSteps)(i,{connectorsOff:!j})})},u[6]=N,u[7]=j,u[8]=k,u[9]=C,u[10]=b,u[11]=g,u[12]=h,u[13]=x,u[14]=c):c=u[14],u[15]!==N||u[16]!==j||u[17]!==k||u[18]!==_||u[19]!==C||u[20]!==b||u[21]
l:{slug:e.slug,authStatus:e.authStatus}}function E(e,t){if(null!=e)try{window.localStorage.setItem(S(e),JSON.stringify({connectors:t}))}catch{}}var j=e.i(869505);let P="connectors",_=[P,"status"],O=y.z.enum(["connected","disconnected","unusable"]),R=x.z.object({slug:w.z.string(),authStatus
lation_report_opened","survey sent"]),I=new Set(["chat_input_started","composer_below_viewport","composer_mode_select","connector_prompt_clicked","edit_image_attach_result","edit_video_attach_result","homepage_cta_click","homepage_section_click","homepage_section_view","model_selected","m
ll;let n=JSON.parse(t);if("object"!=typeof n||null==n)return null;let r=n.connectors;if(!Array.isArray(r))return null;return{connectors:r.map(k).filter(e=>null!=e)}}catch{return null}})(l)??void 0,staleTime:3e5,refetchOnWindowFocus:!0,select:e=
ma,description:r.z.string()})},777062,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.GENERIC_CONNECTOR_FALLBACK_ICON=n.FEATURED_CONNECTOR_SLUGS=n.FEATURED_CODING_GITHUB_SLUG=void 0,n.isFeaturedCodingGithubSlug=u,n.getConnectorLabel=h,n.resolveConnectorExploreCar
ncludes(t))];return i(s,e.acknowledgedSlugs)&&i(a,e.enabledSlugs)?e:{enabledSlugs:a,acknowledgedSlugs:s}},n.MAX_ENABLED_CONNECTORS_PER_TURN=50},627298,e=>{"use strict";var t=e.i(664063);e.s(["SETTINGS_ROUTE",()=>t.DESKTOP_SETTINGS_PATH])},976211,e=>{"use strict";var t=e.i(273127),n=e.i(950
none disabled:opacity-50";function tS(e){let s,a,r,i,o,l,c=(0,n.c)(17),{suggestion:d,disabled:u,onClick:m}=e,h=(0,N.r)("connectors.promptSuggestions");return c[0]===Symbol.for("react.memo_cache_sentinel")?(s=(0,v.c)(tm.c,tv),c[0]=s):s=c[0],c[1]!==m||c[2]!==d.id||c[3]!==d.slug?(a=e=>{(0,tg.
on"],["gmail","Gmail"],["linear","Linear"],["google_calendar","Google Calendar"]],o=new Set(s.map(([e])=>e));n.FEATURED_CONNECTOR_SLUGS=a.map(([e])=>e);let l=[...a,["google_slides","Google Slides"],["google_sheets","Google Sheets"],["dropbox","Dropbox"],["vercel","Vercel"],["supabase","Su
open}function tk(e){let s,a,r,i,o=(0,n.c)(13),{suggestion:l,onSelect:c,disabled:d}=e,u=l.slug;o[0]!==l.slug?(s=(0,tu.getConnectorLabel)(l.slug),o[0]=l.slug,o[1]=s):s=o[1],o[2]!==l.slug||o[3]!==s?(a={slug:u,displayName:s,description:"",authStatus:"disconnected"},o[2]=l.slug,o[3]=s,o[4]=a):
or(e){super(e),this.name="ConnectorRequestError"}}async function q(e,t,n){let r=await fetch(e,{credentials:"same-origin",...n});if(409===r.status&&(0,d.e)(r))throw new d.r(r.status);if(!r.ok)thro
or:n},p[13]=e,p[14]=n,p[15]=i):i=p[15];let O=(0,r.f)(i);p[16]!==O||p[17]!==x||p[18]!==y?(o=e=>{y?x("agent-mode-connector-connect"):((0,N.w)(e),O.mutate(e))},p[16]=O,p[17]=x,p[18]=y,p[19]=o):o=p[19];let R=o;return p[20]!==R||p[21]!==O.isPending?(s={connect:R,mutate:R,isPending:O.i
p:"desktop",connectors:"connectors",offlineModels:"offline-models"},"g",0,r,"j",0,function(e){return e===t.DESKTOP_SETTINGS_PATH||e.startsWith(`${t.DESKTOP_SETTINGS_PATH}/`)},"W",0,function(e){r
rError)("Connector link token request failed",e,{connector_slug:t,connector_flow:"link_token"}),(0,N.W)(t,"failed"),(0,h.f)(S("connectFailed"))},p[8]=v,p[9]=x,p[10]=S,p[11]=E,p[12]=n):n=p[12],p[13]!==e||p[14]!==n?(i={mutationFn:e,onErr
rubrics-v4":a(t.z.enum(["control","treatment-1"])),"agentic-rubrics-v5":a(t.z.enum(["control","treatment-1"])),"disable-connectors-russia":a(n.z.boolean())},i=o.z.object(l).parse({});e.s(["Q",0,i,"p",0,l,"k",0,function(e){return null!=e&&"control"!==e}])},109485,11518,e=>{"use strict";var 
stringify(o))}catch{}};return{enabledSlugs:[],acknowledgedSlugs:[],userId:null,hydrated:!1,overlayDismissNonce:0,dismissConnectorOverlays:()=>e({overlayDismissNonce:i().overlayDismissNonce+1}),connectingSlugs:[],markConnecting:t=>{i().connectingSlugs.includes(t)||e({connectingSlugs:[...i(
t i,s,l,c,u,d=(0,n.c)(18),{label:f,enabled:p,onToggle:m,size:b,ariaLabel:y,disabled:x}=e,w=void 0===b?"sm":b,v=(0,a.r)("connectors.row");d[0]!==y||d[1]!==f||d[2]!==v?(i=y??v("toggleLabel",{connector:f}),d[0]=y,d[1]=f,d[2]=v,d[3]=i):i=d[3];let C=h[w],N=x&&"cursor-not-allowed opacity-50";d[4
t.analytics.capture({action:"connector_disconnected",params:{slug:e}})},"R",0,function(){t.analytics.capture({action:"connector_explore_opened",params:{}})},"E",0,function(){t.analytics.capture({action:"connector_menu_opened",params:{}})},"m",0,function(e,n){t.analytics.capture({action:
tartLink}function V(e){return e.clearConnecting}function J(e){return e.markConnecting}async function Y(e){await q(`/api/connectors/${encodeURIComponent(e)}`,L,{method:"DELETE"})}e.s(["L",0,P,"N",0,function(){let e,n,i,o,s,p=(0,t.c)(23),y=(0,g.x)(g.k),{setLocation:x}=(0,a.useLoginModal)(),w
tener("scroll",a),t.addEventListener("scrollend",o),t.scrollTo({top:0})},ep[2]=ek,ep[3]=eg):eg=ep[3],eg);ef[4]!==ey?(b={connectorsEnabled:ey},ef[4]=ey,ef[5]=b):b=ef[5];let eA=function(e,t){let o,i,n,r,s,c,m,u=(0,a.c)(28);u[0]!==t?(o=void 0===t?{}:t,u[0]=t,u[1]=o):o=u[1];let{connectorsEnabl
tion",cta:"showcase.connectors.cta"},{id:"models",image:"/images/logged-out-homepage/showcase-models.webp",action:"seeModels",heading:"showcase.models.heading",description:"showcase.models.d
window.location.search).get("settings"))??(0,E.W)(W);if(null===e)return void H(null);let t=(0,M.e)(e,{isDesktopApp:A,hasConnectors:P,hasOfflineModels:B});if(q(),null===t)return;let n=E.g[t];$!==n&&U.push(n)},f=[G,q,P,L,B,A,F,V,$,U,H,W],I[12]=G,I[13]=q,I[14]=P,I[15]=L,I[16]=B,I[17]=A,I[18]=
x-col",children:[(0,t.jsx)(ea.f,{}),U?(0,t.jsx)(tE.f,{}):null,e2?(0,t.jsx)(er.f,{header:(0,t.jsx)(em.f,{inHomepage:!0}),connectorsEnabled:U,hero:nz}):(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)("div",{className:"md:absolute md:inset-x-0 md:top-0 md:z-20",children:(0,t.jsx)(em.f,{inHomepage:
z),c=(0,s.a)()&&(e?.enabled??!0);if(a[0]!==l)r=(0,p.P)((0,n.f)({queryKey:[..._,l],queryFn:async()=>{let e=await q("/api/connectors/status",F);return E(l,e.connectors),e},placeholderData:()=>(function(e){if(null==e)return null;try{let t=window.localStorage.getItem(S(e));if(null==t)return nu
{(0,N.W)(t,"failed"),(0,d.m)(),b.c.info(E("message"));return}if(e instanceof c.P&&401===e.status){(0,u.logBrowserInfo)("Connector link token request needs a sign-in",{connector_slug:t,connector_flow:"link_token"}),(0,N.W)(t,"failed"),x("agent-mode-connector-connect");return}(0,u.logBrowse
```

## Connector hand-off / window.open references
```text
(),displayName:w.z.string(),description:w.z.string(),logoUrl:w.z.string().url().optional(),authStatus:O}),T=x.z.object({connectors:v.z.array(I)}),A=x.z.object({authUrl:w.z.string().url(),linkToken:w.z.string().min(1)}),L=x.z.object({success:C.z.literal(!0)});class B extends Error{constructor(e){super(e),this.name="ConnectorRequestError"}}async function q(e,t,n){let
,function(){let e,n,i=(0,t.c)(3),o=(0,f.a)();return i[0]===Symbol.for("react.memo_cache_sentinel")?(e=(0,b.P)((0,a.f)({queryKey:[E,"connection"],queryFn:()=>j("/api/coding/github/connection",r.CodingGithubConnectionSchema),staleTime:3e5})),i[0]=e):e=i[0],i[1]!==o?(n={...e,enabled:o},i[1]=o,i[2]=n):n=i[2],(0,c.f)(n)},"o",0,function(){let e,n,i,a,l,c,u=(0,t.c)(11),d=(0,f
0,function(e){let r,o,a=(0,t.c)(5),l=(0,g.x)(z),c=(0,s.a)()&&(e?.enabled??!0);if(a[0]!==l)r=(0,p.P)((0,n.f)({queryKey:[..._,l],queryFn:async()=>{let e=await q("/api/connectors/status",F);return E(l,e.connectors),e},placeholderData:()=>(function(e){if(null==e)return null;try{let t=window.localStorage.getItem(S(e));if(null==t)return null;let n=JSON.parse(t);if("object"!=type
;eZ(async()=>{let t,n=()=>{};eu.Q.milestone(f,"create_request_started");let d=eu.Q.startPhase(f,"create_request"),u=eu.Q.sendTiming(f);try{if(t=await (0,t7.f)("/api/coding-agent/sessions",{method:"POST",headers:{"Content-Type":"application/json"},credentials:"same-origin",body:JSON.stringify({repoId:eR,repoOwner:l,repoName:c,baseBranch:tf,message:b,...x.length>0?{uploa
TED&&S.getState().open()},s[2]=c,s[3]=o):o=s[3],s[4]!==i||s[5]!==o?(a={mutationFn:i,onSuccess:o},s[4]=i,s[5]=o,s[6]=a):a=s[6],(0,l.f)(a)}function R(){return O("/api/coding/github/connect/start")}async function F(){let e=await fetch("/api/coding/github/disconnect",{method:"POST",credentials:"same-origin"});if(!e.ok)throw new n.CodingAgentRequestError(`Disconnect failed 
[7],(0,r.f)(i)}function M(e){e instanceof d.r||(0,u.logBrowserError)("Connector account sync failed",e,{connector_flow:"sync_accounts"})}function U(){return q("/api/connectors/sync",F,{method:"POST"})}function H(e){return e.userId}let Q=null;function W(e){return e.startLink}function V(e){return e.clearConnecting}function J(e){return e.markConnecting}async function Y(e){awa
_sentinel")?(e=(0,b.P)((0,o.f)({queryKey:[E,"repos"],queryFn:({pageParam:e})=>{let t;return j((t=new URLSearchParams({limit:String(100)}),e&&t.set("cursor",e),`/api/coding/github/repos?${t.toString()}`),r.CodingGithubReposResponseSchema)},initialPageParam:void 0,getNextPageParam:e=>e.hasNextPage?e.nextCursor??void 0:void 0,staleTime:3e5,retry:!1})),u[0]=e):e=u[0],u[1]!
ailed to open",t,{flow:e?.type??"home",status:t instanceof j.P?t.status:void 0}),u(!0),s(null)}},i[0]=e):e=i[0];let m=e,p=(0,c.d)();i[1]!==p?(t=async()=>{let e=window.open("about:blank","_blank");e&&(e.opener=null),s("home"),u(!1);try{let t=await (0,E.e)();if(e){let n;e.location.href=t,ed?.(),n=()=>{(()=>{p.fetchQuery({...(0,E.Q)({fresh:!0}),staleTime:0}).catch(em)})()
am:t})=>{let n;return null==e?{branches:[],nextCursor:null,hasNextPage:!1}:j((n=new URLSearchParams({repoId:String(e),limit:String(100)}),t&&n.set("cursor",t),`/api/coding/github/branches?${n.toString()}`),r.CodingGithubBranchesResponseSchema)},initialPageParam:void 0,getNextPageParam:e=>e.hasNextPage?e.nextCursor??void 0:void 0,enabled:null!=e,staleTime:3e5})),w[0]=e,
it q(`/api/connectors/${encodeURIComponent(e)}`,L,{method:"DELETE"})}e.s(["L",0,P,"N",0,function(){let e,n,i,o,s,p=(0,t.c)(23),y=(0,g.x)(g.k),{setLocation:x}=(0,a.useLoginModal)(),w=(0,j.c)(J),v=(0,j.c)(V),C=(0,j.c)(W),S=
nnect"),E=(0,m.r)("shell.deploymentRefresh"),P=(0,l.f)(),_=K();p[0]!==v||p[1]!==P||p[2]!==w||p[3]!==C||p[4]!==_||p[5]!==S||p[6]!==k?(e=async e=>{let t;w(e);let{authUrl:n,linkToken:r}=await q(`/api/connectors/${encodeURIComponent(e)}/link-token`,A,{method:"POST"});if(!P)return void C({slug:e,linkToken:r});let i=await (t=(0,f.$)(),"function"!=typeof t?.onExternalOpen
ogle/popup-complete","D",0,function(){let e=Math.max(0,window.screenX+(window.outerWidth-500)/2),t=Math.max(0,window.screenY+(window.outerHeight-650)/2);return window.open("about:blank","arena-google-sign-in",`popup,width=500,height=650,left=${e},top=${t}`)},"E",0,function(e){return new Promise(t=>{let r=new BroadcastChannel("arena-google-sign-in-popup"),n=()=>{clearIn
on failed. Please try again.","failed"):new n.GithubOAuthError("GitHub connection failed","failedWithoutReason")))};if(window.addEventListener("message",c),!(i=window.open(t,"github-oauth"))){l(),r(new n.GithubOAuthError("Couldn't open GitHub. Allow pop-ups for this site and try again.","popupBlocked"));return}o=setInterval(()=>{(!i||i.closed)&&setTimeout(()=>{s(()=>e(
ss)throw new B(`Unexpected response shape: ${e}`);return i.data}function z(e){return e.userId}let G=e=>(0,p.P)((0,n.f)({queryKey:[P,"catalog",e],queryFn:()=>q("/api/connectors",T),staleTime:3e5,refetchOnWindowFocus:!0,select:e=>e.connectors}));function D(e){return e.userId}function $(e){return e.userId}function K(){let e,n,i,a=(0,t.c)(8),s=(0,o.d)(),l=(0,g.x)(H);return a[0
tor.commands.extendMarkRange(t.type.name)),t.openOnClick){var s,l;let n=oC(e.state,t.type.name),r=null!=(s=i.href)?s:n.href,a=null!=(l=i.target)?l:n.target;r&&(window.open(r,a),o=!0)}return o}}}))),this.options.linkOnPaste&&r.push((n={editor:this.editor,defaultProtocol:this.options.defaultProtocol,type:this.type,shouldAutoLink:this.options.shouldAutoLink},new e4({key:n
y",0,function(){let e,n,i=(0,t.c)(3),o=(0,f.a)();return i[0]===Symbol.for("react.memo_cache_sentinel")?(e=(0,b.P)((0,a.f)({queryKey:[E,"status"],queryFn:()=>j("/api/coding/github/status",r.CodingGithubStatusResponseSchema),staleTime:3e5})),i[0]=e):e=i[0],i[1]!==o?(n={...e,enabled:o},i[1]=o,i[2]=n):n=i[2],(0,c.f)(n)},"H",0,function(){return O("/api/coding/github/connect
scripts discovered: 60, fetched: 60
```

## First-party API route literals
```text
"/api/bug-reports"
"/api/bug-reports/desktop"
"/api/coding-agent/sessions"
"/api/coding/github/connect/install"
"/api/coding/github/connect/start"
"/api/coding/github/connection"
"/api/coding/github/disconnect"
"/api/coding/github/status"
"/api/connectors"
"/api/connectors/status"
"/api/connectors/sync"
"/api/early_access_features/?token="
"/api/me"
"/api/product_tours/?token="
"/api/surveys/?token="
"/api/web_experiments/?token="
"/auth/"
"/images/cta/arena-api.webp"
"/images/logged-out-homepage/more-api-background.webp"
"/images/logged-out-homepage/more-api-lockup.svg"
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
```
