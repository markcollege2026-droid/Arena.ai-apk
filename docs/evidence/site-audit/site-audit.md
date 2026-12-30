# Live site audit

Run: https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/52770445466
UTC: 2026-12-30 14:32:58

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
| oauth-google | 200 | https://accounts.google.com/o/oauth2/v2/auth?response_type=code&client_id=example.invalid&redirect_uri=https%3A%2F%2Farena.ai%2F | https://accounts.google.com/signin/oauth/error?authError=Cg9pbnZhbGlkX3JlcXVlc3QSIU1pc3NpbmcgcmVxdWlyZWQgcGFyYW1ldGVyOiBzY29wZRo3aHR0cHM6Ly9kZXZlbG9wZXJzLmdvb2dsZS5jb20vaWRlbnRpdHkvcHJvdG9jb2xzL29hdXRoMiCQAw&flowName=GeneralOAuthFlow&client_id=example.invalid&as=S-519810364%3A1798641140842919&aes=AYsA2T1t8YatoJsXRk2psKE3xII0 |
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
"connector_prompt_clicked",params:{prompt_id:e,connector_slug:n,source:"landing"}})},"N",0,function(e,n){t.analytics.capture({action:"connector_toggled",params:{slug:e,enabled:n}})},"D",0,function(e){return 0===e.len
"span",{className:I,children:(0,t.jsx)(B,{})})]}):(0,t.jsxs)("button",{type:"button","aria-label":X("row.connectLabel",{connector:s.GITHUB_BRAND_NAME}),"aria-busy":y,disabled:y,onClick:V,className:(0,A.c)("group/connector-row text-start disabled:cursor-not-allowed disabled:opacity-50",k),
()=>{E.current||(E.current=!0,h(u.linkToken),(0,v.W)(u.slug,"failed"),f(u.slug),(0,g.f)(m("linkLoadFailed"),void 0,{id:"connector-link-load-failed",duration:1/0,closeButton:!0}))},d[13]=f,d[14]=h,d[15]=u.linkToken,d[16]=u.slug,d[17]=m,d[18]=l):l=d[18];let R=l;return d[19]!==O||d[20]!==R||
(0,n.c)(12),{onClick:u}=e,p=(0,c.r)("connectors.menu");return d[0]!==p?(r=p("viewAll"),d[0]=p,d[1]=r):r=d[1],d[2]===Symbol.for("react.memo_cache_sentinel")?(a=(0,A.c)(k,"text-text-primary text-sm"),d[2]=a):a
(741069);function r(e){return e.ipCountry}e.s(["f",0,function(){let e,a=(0,t.c)(3),o=(0,i.x)(r),s=!0===(0,n.M)("disable-connectors-russia");return a[0]!==s||a[1]!==o?(e=s&&o?.toUpperCase()==="RU",a[0]=s,a[1]=o,a[2]=e):e=a[2],!e}])},619166,e=>{"use strict";var t=e.i(461226),n=e.i(143189),i=
)(),J=(0,C.y)(),G=(0,m.$)("md")&&!W,H=(0,d.c)(L);A[0]!==$||A[1]!==K||A[2]!==q||A[3]!==W?(e=(0,R.e)($,{isDesktopApp:W,hasConnectors:K,hasOfflineModels:q}),A[0]=$,A[1]=K,A[2]=q,A[3]=W,A[4]=e):e=A[4];let V=e,X=(0,g.x)(),Q=function(e){let[t,n]=(0,h.useState)(+!!e),[i,r]=(0,h.useState)(e);retur
)(e),authStatus:t}))]},n.buildFeaturedConnectorMenuItems=function(e,t,n){var r;let i=new Map((e??[]).map(e=>[e.slug,e.authStatus])),a=new Map((n??[]).map(e=>[e.slug,e]));return[...(r=s.map(([e,t])=>({slug:e,
),{disconnectGithub:y,isDisconnecting:v}=(0,eD.f)(),j=(0,eI.H)(),N=(0,eU.f)(),E=(0,k.r)("coding.configMenu"),w=(0,k.r)("connectors.row");_[0]!==N||_[1]!==j?(e=()=>{eC.analytics.capture({action:"coding_github_connect_clicked",params:{surface:"config_menu"}}),j.mutate(void 0,{onError:e=>(0,e
){if(!n){if("u"<typeof crypto||!crypto.getRandomValues)throw Error("crypto.getRandomValues() not supported. See https://github.com/uuidjs/uuid#getrandomvalues-not-supported");n=crypto.getRandomValues.bind(crypto)}return n(o)}},953276,(e,t,r)=>{"use strict";function n(e,t){return e<<t|e>>>3
,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.getConnectorDescription=function(e,t){let n=t?.trim();return n||(r[e]??"Connect this app to use its tools in Agent chats.")};let r={airtable:"Build and query flexible datab
,...null==u.triggerAddress?{}:{triggerAddress:u.triggerAddress}}:null,productMode:u.productMode,feedbackType:"check_in",connectorsEnabled:!0===u.connectorsEnabled,rubricsEnabled:!0===u.rubricsEnabled,rubricsArm:u.rubricsArm??null,rubricsVersion:u.rubricsVersion??null,pinnedModel:u.pinnedMo
,0,h,"I",0,u,"L",0,g])},505280,e=>{"use strict";var t=e.i(696057);e.s(["W",0,function(e,n){t.analytics.capture({action:"connector_connect_completed",params:{slug:e,outcome:n}})},"w",0,function(e){t.analytics.capture({action:"connector_connect_started",params:{slug:e}})},"x",0,function(e){
,i[0]=e,i[1]=s,i[2]=t,i[3]=r):(t=i[2],r=i[3]),(0,p.useEffect)(t,r)}function ed(){let e,r,i,s,o,l=(0,n.c)(10),c=(0,h.r)("connectors.exploreDialog");return l[0]!==c?(e=c("title"),l[0]=c,l[1]=e):e=l[1],l[2]!==c?(r=c("description"),l[2]=c,l[3]=r):r=l[3],l[4]!==e||l[5]!==r?(i=(0,t.jsx)(a.p,{tit
,l=e.i(519050),c=e.i(130113),d=e.i(488309),u=e.i(726021);function p(e){let r,a,i,o,l=(0,n.c)(9),{status:d}=e,u=(0,c.r)("connectors.githubOutageNotice");return(0,s.shouldShowGithubOutageBanner)(d.indicator)?(l[0]!==u?(r=u("label"),l[0]=u,l[1]=r):r=l[1],l[2]!==u?(a=u.rich("message",{link:m})
,l[12]=s):(o=l[11],s=l[12]),(0,i.useEffect)(o,s),null}function _(e){let r,a,o,s,l,c,d=(0,n.c)(25),{link:u}=e,m=(0,y.r)("connectors.errors"),h=(0,x.c)(j),f=(0,x.c)(A),_=(0,x.c)(S),{mutateAsync:T}=(0,b.z)(),E=(0,i.useRef)(!1);d[0]!==f||d[1]!==h||d[2]!==_||d[3]!==u.linkToken||d[4]!==u.slug||d
,t){return e.length===t.length&&e.every((e,n)=>e===t[n])}Object.defineProperty(n,"__esModule",{value:!0}),n.MAX_ENABLED_CONNECTORS_PER_TURN=void 0,n.parseEnabledConnectorsState=function(e){let t="object"==typeof e&&null!==e?e:{};return{enabledSlugs:r(t.enabledSlugs),acknowledgedSlugs:r(t.a
-x-4 data-[state=unchecked]:translate-x-0"})})]}):(0,t.jsxs)("button",{type:"button","aria-label":I("row.connectLabel",{connector:s.GITHUB_BRAND_NAME}),disabled:w,onClick:()=>v("connector"),className:"hover:bg-surface-tertiary flex w-full items-center gap-2 px-3 py-2 text-start transition
.GITHUB_BRAND_NAME}),(0,t.jsx)("span",{className:I,children:(0,t.jsx)("span",{className:"text-text-tertiary group-hover/connector-row:text-text-primary shrink-0 text-xs",children:X(y?"row.connecting":"row.connect")})})]}),h[6]=R,h[7]=x,h[8]=S,h[9]=V,h[10]=E,h[11]=b,h[12]=C,h[13]=y,h[14]=U
.isNewConnectorSlug)(l)?(0,t.jsx)(y.f,{variant:"info",size:"small",className:"shrink-0 leading-3",children:u("newBadge")}):null,o[2]=l,o[3]=u,o[4]=i):i=o[4],o[5]!==a||o[6]!==i?
.linkToken)},h={"https://ah-api-factory-usw2.factorymerge.com":"https://ah-cdn.factorymerge.com/initialize.js","https://connectors-api.factory.ai":"https://ah-cdn.factorymerge.com/initialize.js"},f=function(e){var t,n,a,l,f,p,g,y,v,b,x,w,_,k,C,S=r({},e),A=(n=(t={src:function(){if(null!=S&&
.useRef)(null);l[0]!==g||l[1]!==f||l[2]!==d?(e=()=>{let e=e=>{var t;if("object"!=typeof(t=e.data)||null===t||t.type!==H.CONNECTOR_AUTH_MESSAGE_TYPE)return;if(!(0,P.f)(e.origin)){w.current||(w.current=!0,(0,p.logBrowserError)("Connector auth message rejected for unexpected origin",void 0,{
0,eI.$)(),m=(0,eL.o)(tC),h=l||u;return r[0]!==d||r[1]!==c||r[2]!==o||r[3]!==m||r[4]!==i?(s=e=>{c?(o(i.prompt,e),m()):d("connector")},r[0]=d,r[1]=c,r[2]=o,r[3]=m,r[4]=i,r[5]=s):s=r[5],r[6]!==i||r[7]!==h||r[8]!==s?(a=(0,t.jsx)(tE,{suggestion:i,disabled:h,onClick:s}),r[6]=i,r[7]=h,r[8]=s,r[9
0,r.isFeaturedCodingGithubSlug)(e.slug);function eh(){let e,r,i,a,o,c,d,f,m,x,g,b=(0,n.c)(25),v=(0,h.r)("shell.settings.connectors"),[S,_]=(0,p.useState)("");return b[0]!==v?(e=v("searchLabel"),b[0]=v,b[1]=e):e=b[1],b[2]!==e?(r=(0,t.jsx)("span",{className:"sr-only",children:e}),b[2]=e,b[3]
0,t.jsx)(eo.f,{}),(0,t.jsx)(O.f,{}),Q?(0,t.jsx)(tT.f,{}):null,e6?(0,t.jsx)(el.f,{header:(0,t.jsx)(ep.f,{inHomepage:!0}),connectorsEnabled:Q,hero:n0}):(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)("div",{className:"md:absolute md:inset-x-0 md:top-0 md:z-20",children:(0,t.jsx)(ep.f,{inHomepage:
5]=m):(d=C[24],m=C[25]),(0,h.useEffect)(d,m),C[26]!==q||C[27]!==P||C[28]!==$||C[29]!==F?(v=(0,R.e)(q,{isDesktopApp:F,hasConnectors:P,hasOfflineModels:$}),C[26]=q,C[27]=P,C[28]=$,C[29]=F,C[30]=v):v=C[30];let Q=v,[Y,Z]=(0,h.useState)(!1),ee=L&&O&&P,et=ee&&(B===_.e||A&&!X&&"connectors"===Q);C
:E}=(0,j.f)(),C=(0,u.o)(G),U=(0,u.o)(P),R=(0,u.o)(O),z=(0,M.c)(L),F=!x&&null!=_.data,H=b?"opacity-50":void 0,X=(0,c.r)("connectors");h[2]!==v||h[3]!==z||h[4]!==b?(i=()=>{z(),v(b?"session_connector":"connector")},h[2]=v,h[3]=z,h[4]=b,h[5]=i):i=h[5];let V=i;return h[6]!==R||h[7]!==x||h[8]!==
:e=d[0],e}e.s(["f",0,function(){let e,r,a,o=(0,n.c)(1);return(null===(r=(0,i.useRef)(null)).current&&(r.current=Symbol("connectors-runtime")),a=r.current,(0,i.useEffect)(()=>(V.push(a),$(),()=>{let e=V.indexOf(a);-1!==e&&(V.splice(e,1),$())}),[a]),(0,i.useSyncExternalStore)(G,()=>V[0]===a,
:r=s[3],s[4]!==e?(i=(0,t.jsx)(z.j,{section:"notifications",legacyTitle:e,children:r}),s[4]=e,s[5]=i):i=s[5],i},"SettingsConnectorsPane",0,ed,"SettingsNotificationsPane",0,el,"SettingsPage",0,function(){let e,r=(0,n.c)(6),s=(0,h.r)("shell.settings"),a=(0,z.A)(),o=(0,c.f)(),l=(0,er.Q)(),d=!0
>eK.current?.click(),maxSizeLabel:ts("maxFileSize",{size:s.MAX_AGENT_UPLOAD_BYTES/1048576}),disabled:tP,isDragActive:eY,connectorsEnabled:Q,openRequested:nH,onOpenRequestHandled:nK}),(0,t.jsx)(L.f,{value:"work"}),tx&&!tv?(0,t.jsx)(R,{value:tb,onChange:t_,disabled:tP,className:ta?"max-md:ma
CLIENT_INTERACTION_FIELD]:v,clientPlatform:(0,i.clientPlatformFromUserAgent)(navigator.userAgent),...q.length>0?{enabledConnectors:q}:{},...tp?{modelId:tp}:{}})}),c(t.ok?"success":"error"),ef.Q.milestone(m,"create_response_headers"),n=ef.Q.startPhase(m,"create_json"),!t.ok){let e=await (0,
Item(n(e));if(null==i)return null;let r=JSON.parse(i);if("object"!=typeof r||null==r)return null;return(0,t.parseEnabledConnectorsState)(r)}catch{return null}}let r=(0,e.i(491117).$)((e,r)=>{let o=t=>{e(t);var i=r().userId,o={enabledSlugs:r().enabledSlugs,acknowledgedSlugs:r().acknowledged
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,t])},433849,e=>{"use strict";var t
Please report this to https://github.com/markedjs/marked.`,e){let e="<p>An error occurred:</p><pre>"+dl(n.message+"",!0)+"</pre>";return t?Promise.resolve(e):e}if(t)return Promise.reject(n);throw n}}}
STATUS.CONNECTED,{connect:v,isPending:w}=(0,d.$)(),y=(0,u.o)(g),A=(0,u.o)(b),N=(0,u.o)(f),k=!x&&null!=_.data,I=(0,c.r)("connectors");return m[0]!==N||m[1]!==v||m[2]!==x||m[3]!==y||m[4]!==w||m[5]!==A||m[6]!==I?(e=x?(0,t.jsxs)("div",{className:"flex w-full items-center gap-2 px-3 py-2",child
[13]=o,d[14]=l):l=d[14],l}function D(){let e,r,a,i,o,l=(0,n.c)(13),{isCodingSession:d}=(0,v.F)(),u=(0,C.f)(),p=(0,c.r)("connectors.github");return l[0]!==p?(e=p("togglePanel"),l[0]=p,l[1]=e):e=l[1],l[2]!==p?(r=p("togglePanel"),l[2]=p,l[3]=r):r=l[3],l[4]!==d||l[5]!==r?(a=(0,t.jsx)(w.H,{labe
[2]!==u||c[3]!==d?(t=u===d?p:(0,a.d)(d),c[1]=p,c[2]=u,c[3]=d,c[4]=t):t=c[4];let i=t;c[5]!==i?(r=i.slice(0,n.MAX_ENABLED_CONNECTORS_PER_TURN),c[5]=i,c[6]=r):r=c[6],l=r}return l}],708846);var l=e.i(239961),c=e.i(820388);let d={agentic_chat_submit:3e4,chat_submit:15e3,review_feedback:15e3},u=
]!==E||h[11]!==b||h[12]!==C||h[13]!==y||h[14]!==U||h[15]!==H||h[16]!==X?(o=x?(0,t.jsxs)("div",{className:(0,A.c)("group/connector-row",k,H,b&&"cursor-not-allowed"),children:[(0,t.jsx)(N.E,{slug:r.FEATURED_CODING_GITHUB_SLUG,size:N.r,className:"shrink-0"}),(0,t.jsx)("span",{className:"text
],c}function k(e){return{detail:e.detail,problem_type:e.problem_type??null}}function C(){}function S(e){return e.dismissConnectorOverlays}function A(e){return e.clearConnecting}function j(e){return e.clearPendingLink}function T(){let e,i,r=(0,n.c)(4),a=(0,x.c)(L);return 0===a.length?null:
],s[2]===Symbol.for("react.memo_cache_sentinel")?(r=(0,t.jsx)(ed,{}),s[2]=r):r=s[2],s[3]!==e?(i=(0,t.jsx)(z.j,{section:"connectors",legacyTitle:e,children:r}),s[3]=e,s[4]=i):i=s[4],i):null},"DesktopSettingsPage",0,function(){let e,r,i,s=(0,n.c)(7),a=(0,h.r)("shell.settings"),o=(0,z.A)(),l=
]=L,d[10]=o):o=d[10];let O=o;d[11]!==u.slug?(s=e=>{(0,p.logBrowserError)("Merge embedded Link validation error",void 0,{connector_slug:u.slug,connector_flow:"link_validation",connector_link_validation_errors:e.map(k)})},d[11]=u.slug,d[12]=s):s=d[12];let N=s;d[13]!==f||d[14]!==h||d[15]!==u
]=e,m[18]=r,m[19]=a,m[20]=s,m[21]=o):o=m[21],o}return m[22]===Symbol.for("react.memo_cache_sentinel")?(r=(0,A.c)("group/connector-row",k),m[22]=r):r=m[22],m[23]!==h.slug?(a=(0,t.jsx)(N.E,{slug:h.slug,size:N.r,className:"shrink-0"}),m[23]=h.slug,m[24]=a):a=m[24],m[25]!==f.label||m[26]!==h.
]}),o[5]=a,o[6]=i,o[7]=s):s=o[7],s}function E(e){let r,a,i,s,o,l,d,u,p,m=(0,n.c)(57),{item:h}=e,f=(0,w.l)(h),b=(0,c.r)("connectors.row");if(!f.connected&&!f.unusable){let e,n,r,a,i,s,o;m[0]!==f.label||m[1]!==b?(e=b("connectLabel",{connector:f.label}),m[0]=f.label,m[1]=b,m[2]=e):e=m[2];let 
_PICK_COUNT=a.GETTING_STARTED_STEP_IDS=a.GETTING_STARTED_PICKABLE_STEP_IDS=void 0,a.pickGettingStartedSteps=function(e,{connectorsOff:t}){return a.GETTING_STARTED_PICKABLE_STEP_IDS.filter(a=>!e.includes(a)&&!(t&&"connect_tool"===a)).slice(0,a.GETTING_STARTED_PICK_COUNT)},a.gettingStartedCa
connector_auth_reject_reason:"origin_mismatch",messageOrigin:e.origin}));return}let n="string"==typeof e.data.connectorSlug?e.data.connectorSlug:null;if(!0!==e.data.success){null!=n&&((0,p.logBrowserError)("Connector OAuth callback reported failure",void 0,{connector_slug:n,conne
e=>"disconnected"!==e.authStatus&&!t.has(e.slug)&&!h(e.slug)).sort((e,t)=>r(e.slug).localeCompare(r(t.slug)))}n.GENERIC_CONNECTOR_FALLBACK_ICON="mdi:connection";let m={google_drive:"Drive",google_docs:"Docs",google_calendar:"Calendar",google_slides:"Slides",google_sheets:"Sheets"}},333351
eady:y,error:v}=f(t);l[5]!==v||l[6]!==m?(r=()=>{null!=v&&((0,p.logBrowserError)("Merge embedded Link failed to load",v,{connector_link_reject_reason:"script_load_failed",connector_link_error_type:v.type,connector_link_error_message:v.message||null,connector_link_error_filename:v.filename|
eneral","general"],["notifications","notifications"],["desktop","desktop"],["keyboard-shortcuts","desktop"],["connectors","connectors"],["offline-models","offlineModels"]]);t.s(["e",0,n,"a",0,s,"i",0,"settings-section","K",0,{general:"general",notifications:"notifications",deskto
ent){if(E.current=!0,h(u.linkToken),!e){(0,v.W)(u.slug,"exited"),f(u.slug),T().catch(C);return}_(),T().then(e=>{let t=e.connectors.some(e=>e.slug===u.slug&&"connected"===e.authStatus);(0,v.W)(u.slug,t?"connected":"failed")}).catch(()=>(0,v.W)(u.slug,"failed")).finally(()=>f(u.slug))}},d[0]
f.label||m[33]!==f.unusable||m[34]!==b?(s=f.unusable?(0,t.jsx)("button",{type:"button","aria-label":b("reconnectLabel",{connector:f.label}),disabled:f.isDisconnecting||f.isMintingLink||!f.authVerified,onClick:f.handleReconnect,className:"text-text-tertiary hover:text-text-primary shrink-0
fflineModels?"offlineModels":null:"notifications"===t?"notifications":"desktop"===t?e.isDesktopApp?"desktop":"general":"connectors"===t&&e.hasConnectors?"connectors":"general"},"R",0,function(){let t=(0,n.f)(),e=(0,i.f)();return!!t&&(!e||"function"==typeof(0,o.$)()?.onOpenSettings)},"W",0,
focus-visible:pointer-events-auto focus-visible:opacity-100 disabled:cursor-not-allowed disabled:opacity-50 group-hover/connector-row:pointer-events-auto group-hover/connector-row:opacity-100 [@media(hover:none)]:pointer-events-auto [@media(hover:none)]:opacity-100";function S(e){let a,i,
formFromUserAgent)(navigator.userAgent),timezone:Intl.DateTimeFormat().resolvedOptions().timeZone,...q.length>0?{enabledConnectors:q}:{},...tp?{modelId:tp}:{},...tx&&"automatic"!==tb?{harnessId:tb}:{}})})}catch(e){throw o("error"),e}finally{d?.(s)}return o(s.ok?"success":"error"),ef.Q.mile
gment,{children:[m,h]}),v[19]=m,v[20]=h,v[21]=f):f=v[21],f}e.s(["f",0,function(e){let r,i,s,o=(0,n.c)(10);if(o[0]!==e?({connectorsEnabled:r,...i}=e,o[0]=e,o[1]=r,o[2]=i):(r=o[1],i=o[2]),!r){let e,n,r;if(o[3]!==i){let{sessionSurface:t,...n}=i;e=n,o[3]=i,o[4]=e}else e=o[4];return o[5]===Symb
gth?{}:{has_connectors_enabled:!0,enabled_connector_count:e.length,enabled_connector_slugs:[...e]}}])},869505,e=>{"use strict";var t=e.i(753580);function n(e){return`agent-enabled-connectors:${e}`}function i(e){if(null==e)return null;try{let i=
href:D.NOTIFICATION_SETTINGS_ROUTE,icon:g.f},...j?[{id:"desktop",href:I.DESKTOP_SETTINGS_ROUTE,icon:b.f}]:[],...O?[{id:"connectors",href:R.e,icon:y.f}]:[],...T?[{id:"offlineModels",href:R.a,icon:v.f}]:[]].map(e=>u?(0,t.jsx)(a,{icon:e.icon,label:E(e.id),active:e.id===d,onClick:()=>u(e.id)},
i=m[11],m[12]!==i?(s=(0,t.jsx)("span",{className:I,children:(0,t.jsx)("span",{className:"text-text-tertiary group-hover/connector-row:text-text-primary shrink-0 text-xs",children:i})}),m[12]=i,m[13]=s):s=m[13],m[14]!==f.handleConnect||m[15]!==f.isConnecting||m[16]!==f.isMintingLink||m[17]
i=o[12],i}function tA(e){let s,a,r,i,o,l,c,d,u,m,h,f,p=(0,n.c)(23),{onSelect:g,disabled:x}=e,b=void 0!==x&&x,_=(0,k.r)("connectors.promptSuggestions"),[y,v]=(0,E.useState)(!1),j=(0,tS.r)();p[0]!==j?(s=()=>{j()},a=[j],p[0]=j,p[1]=s,p[2]=a):(s=p[1],a=p[2]),(0,E.useEffect)(s,a),p[3]===Symbol.
int overflow-hidden rounded-xl border px-4 py-1",children:(0,t.jsx)(o.c,{showAppIconBadge:!0})}),r[0]=e):e=r[0],e}e.s(["ConnectorSettingsPage",0,function(){let e,r,i,s=(0,n.c)(5),a=(0,h.r)("shell.settings"),o=(0,z.A)(),l=(0,z.b)();return(ec(!1!==o&&(!0!==o||l)?null:F.SETTINGS_ROUTE),!0===o
ion f(){let e=await m(),t={mediation:"required",identity:{context:"signin",mode:"active",providers:[{configURL:"https://accounts.google.com/gsi/fedcm/config/active.json",clientId:"899073161779-tneq1jnh66s8kfvckhedkhp8kvkj8lnp.apps.googleusercontent.com",nonce:e.hashed,fields:["name","email","pictur
iv",{className:"flex w-full flex-col",children:[o,l]}),h[21]=o,h[22]=l,h[23]=m):m=h[23],m}function L(e){return e.dismissConnectorOverlays}function O(e){return e.close}function P(e){return e.open}function G(e){return e.isOpen}var z=e.i(592498),F=e.i(838657);function H(e){let r,a,i,s,o,l,d=
jsx)(S.f,{}),"notifications"===V&&(0,t.jsx)(N.SettingsNotificationsPane,{}),"desktop"===V&&(0,t.jsx)(I.L,{settings:J}),"connectors"===V&&(0,t.jsx)(N.SettingsConnectorsPane,{}),"offlineModels"===V&&(0,t.jsx)(j.SettingsOfflineModelsPane,{})]}):null,A[16]=J,A[17]=V,A[18]=b):b=A[18];let en=b;i
l!=y||t))return;w.F.setState({pickSent:!0});let n=[...x,...h];g({action:"picked",steps:(0,i.pickGettingStartedSteps)(n,{connectorsOff:!v})})},u[6]=y,u[7]=v,u[8]=b,u[9]=E,u[10]=g,u[11]=h,u[12]=x,u[13]=f,u[14]=c):c=u[14],u[15]!==y||u[16]!==v||u[17]!==b||u[18]!==j||u[19]!==E||u[20]!==g||u[21]
lug,e.authStatus]));return[...l.map(([e,n])=>{let r=m[e]??n;return{slug:e,displayName:r,description:(0,i.getConnectorDescription)(e),authStatus:t.get(e)??"disconnected"}}),...f(e,c).map(({slug:e,authStatus:t})=>({slug:e,displayName:p(e),description:(0,i.getConnectorDescription
lug}function F(e){return"connected"===e.authStatus}function B(e){return e.clearConnecting}function z(e){return e.dismissConnectorOverlays}function K(e){return e.hydrated}function U(e){return e.syncConnected}let V=[],X=new Set;function $(){for(let e of X)e()}function G(e){return X.add(e),(
m[56],p}var M=e.i(869505),j=e.i(505134),C=e.i(558827);function B(){let e,r,a,i,o,l,d=(0,n.c)(15),u=(0,C.f)(),p=(0,c.r)("connectors.row");return d[0]!==p?(e=p("connectLabel",{connector:s.GITHUB_BRAND_NAME}),d[0]=p,d[1]=e):e=d[1],d[2]!==p?(r=p("connectLabel",{connector:s.GITHUB_BRAND_NAME}),
ma,description:r.z.string()})},777062,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.GENERIC_CONNECTOR_FALLBACK_ICON=n.FEATURED_CONNECTOR_SLUGS=n.FEATURED_CODING_GITHUB_SLUG=void 0,n.isNewConnectorSlug=function(e){return u.has(e)},n.isFeaturedCodingGithubSlug=h,
n e!==i&&(r(e),e&&n(t+1)),t}(null!==V);A[5]!==B||A[6]!==V?(i=()=>{"connectors"===V&&B()},A[5]=B,A[6]=V,A[7]=i):i=A[7];let Y=i;(0,c.f)(Y),A[8]!==H?(o=e=>{H&&e.preventDefault()},A[8]=H,A[9]=o):o=A[9];let Z=o;A[10]!==H?(f=e=>{if(H)return vo
n.getConnectorLabel=p,n.resolveConnectorExploreCardLabel=function(e){let t=m[e.slug];return t||p(e.slug,e.displayName)},n.buildViewAllConnectorsModalItems=function(e){let t=new Map((e??[]).map(e=>[e.s
nceof i}n.RunStatusUnavailableError=i},607925,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.CONNECTOR_AUTH_MESSAGE_TYPE=void 0,n.CONNECTOR_AUTH_MESSAGE_TYPE="connector-auth"},143189,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.terri
ncludes(t))];return i(s,e.acknowledgedSlugs)&&i(a,e.enabledSlugs)?e:{enabledSlugs:a,acknowledgedSlugs:s}},n.MAX_ENABLED_CONNECTORS_PER_TURN=50},627298,e=>{"use strict";var t=e.i(664063);e.s(["SETTINGS_ROUTE",()=>t.DESKTOP_SETTINGS_PATH])},976211,e=>{"use strict";var t=e.i(273127),n=e.i(950
none disabled:opacity-50";function tE(e){let s,a,r,i,o,l,c=(0,n.c)(17),{suggestion:d,disabled:u,onClick:m}=e,h=(0,k.r)("connectors.promptSuggestions");return c[0]===Symbol.for("react.memo_cache_sentinel")?(s=(0,S.c)(tg.c,tk),c[0]=s):s=c[0],c[1]!==m||c[2]!==d.id||c[3]!==d.slug?(a=e=>{(0,ty.
on"],["gmail","Gmail"],["linear","Linear"],["google_calendar","Google Calendar"]],o=new Set(s.map(([e])=>e));n.FEATURED_CONNECTOR_SLUGS=a.map(([e])=>e);let l=[...a,["google_slides","Google Slides"],["google_sheets","Google Sheets"],["dropbox","Dropbox"],["vercel","Vercel"],["supabase","Su
open}function tI(e){let s,a,r,i,o=(0,n.c)(13),{suggestion:l,onSelect:c,disabled:d}=e,u=l.slug;o[0]!==l.slug?(s=(0,tp.getConnectorLabel)(l.slug),o[0]=l.slug,o[1]=s):s=o[1],o[2]!==l.slug||o[3]!==s?(a={slug:u,displayName:s,description:"",authStatus:"disconnected"},o[2]=l.slug,o[3]=s,o[4]=a):
p:"desktop",connectors:"connectors",offlineModels:"offline-models"},"g",0,i,"j",0,function(t){return t===e.DESKTOP_SETTINGS_PATH||t.startsWith(`${e.DESKTOP_SETTINGS_PATH}/`)},"W",0,function(t){r
ped((0,o.b)(n,e),t))}],111923)},570031,t=>{"use strict";var e=t.i(664063);let s="/settings/offline-models",n="/settings/connectors",i={general:e.DESKTOP_SETTINGS_PATH,notifications:e.NOTIFICATION_SETTINGS_PATH,desktop:e.DESKTOP_SETTINGS_TAB_PATH,connectors:n,offlineModels:s},r=new Map([["g
s,o=(0,n.c)(8),{slug:l,label:d}=e,u=(0,c.r)("connectors.row");return o[0]!==d?(a=(0,t.jsx)("span",{className:"text-text-primary min-w-0 truncate text-sm",children:d}),o[0]=d,o[1]=a):a=o[1],o[2]!==l||o[3]!==u?(i=(0,r
sConnecting,c=f.isMintingLink,d=f.handleConnect;return m[3]===Symbol.for("react.memo_cache_sentinel")?(n=(0,A.c)("group/connector-row text-start disabled:cursor-not-allowed disabled:opacity-50",k),m[3]=n):n=m[3],m[4]!==h.slug?(r=(0,t.jsx)(N.E,{slug:h.slug,size:N.r,className:"shrink-0"}),m
size:"md",ariaLabel:X("github.togglePanel")})]})]}):b?(0,t.jsxs)("div",{"aria-disabled":"true",className:(0,A.c)("group/connector-row cursor-not-allowed",k,H),children:[(0,t.jsx)(N.E,{slug:r.FEATURED_CODING_GITHUB_SLUG,size:N.r,className:"shrink-0"}),(0,t.jsx)("span",{className:"text-text
stringify(o))}catch{}};return{enabledSlugs:[],acknowledgedSlugs:[],userId:null,hydrated:!1,overlayDismissNonce:0,dismissConnectorOverlays:()=>e({overlayDismissNonce:r().overlayDismissNonce+1}),connectingSlugs:[],markConnecting:t=>{r().connectingSlugs.includes(t)||e({connectingSlugs:[...r(
t.analytics.capture({action:"connector_disconnected",params:{slug:e}})},"R",0,function(){t.analytics.capture({action:"connector_explore_opened",params:{}})},"E",0,function(){t.analytics.capture({action:"connector_menu_opened",params:{}})},"m",0,function(e,n){t.analytics.capture({action:
ta,s=c,g=(0,n.c)(4),_=s?.includeFeaturedCodingGithub,x=(0,V.M)(),g[0]!==x.data||g[1]!==_||g[2]!==i?(b=(0,r.buildFeaturedConnectorMenuItems)(i,{includeFeaturedCodingGithub:_},x.data),g[0]=x.data,g[1]=_,g[2]=i,g[3]=b):b=g[3],b),{exploreOpen:N,setExploreOpen:k}=function(){let e,t,r,a,i,s=(0,
window.location.search).get("settings"))??(0,_.W)(K);if(null===e)return void H(null);let t=(0,R.e)(e,{isDesktopApp:F,hasConnectors:P,hasOfflineModels:$});if(G(),null===t)return;let n=_.g[t];B!==n&&U.push(n)},m=[q,G,P,L,$,F,A,X,B,U,H,K],C[12]=q,C[13]=G,C[14]=P,C[15]=L,C[16]=$,C[17]=F,C[18]=
|null,connector_link_browser_online:"u"<typeof navigator?null:navigator.onLine}),m())},a=[v,m],l[5]=v,l[6]=m,l[7]=r,l[8]=a):(r=l[7],a=l[8]),(0,i.useEffect)(r,a);let b=(0,i.use
```

## Connector hand-off / window.open references
```text
;e1(async()=>{let t,n=()=>{};ef.Q.milestone(m,"create_request_started");let c=ef.Q.startPhase(m,"create_request"),u=ef.Q.sendTiming(m);try{if(t=await (0,nr.f)("/api/coding-agent/sessions",{method:"POST",headers:{"Content-Type":"application/json"},credentials:"same-origin",body:JSON.stringify({repoId:eO,repoOwner:e,repoName:a,baseBranch:tS,message:_,...p.length>0?{uploa
ailed to open",t,{flow:e?.type??"home",status:t instanceof k.P?t.status:void 0}),u(!0),s(null)}},i[0]=e):e=i[0];let m=e,p=(0,d.d)();i[1]!==p?(t=async()=>{let e=window.open("about:blank","_blank");e&&(e.opener=null),s("home"),u(!1);try{let t=await (0,z.e)();if(e){let n;e.location.href=t,ex?.(),n=()=>{(()=>{p.fetchQuery({...(0,z.Q)({fresh:!0}),staleTime:0}).catch(eg)})()
ogle/popup-complete","D",0,function(){let e=Math.max(0,window.screenX+(window.outerWidth-500)/2),t=Math.max(0,window.screenY+(window.outerHeight-650)/2);return window.open("about:blank","arena-google-sign-in",`popup,width=500,height=650,left=${e},top=${t}`)},"E",0,function(e){return new Promise(t=>{let n=new BroadcastChannel("arena-google-sign-in-popup"),r=()=>{clearIn
tor.commands.extendMarkRange(t.type.name)),t.openOnClick){var s,l;let n=oC(e.state,t.type.name),r=null!=(s=i.href)?s:n.href,a=null!=(l=i.target)?l:n.target;r&&(window.open(r,a),o=!0)}return o}}}))),this.options.linkOnPaste&&r.push((n={editor:this.editor,defaultProtocol:this.options.defaultProtocol,type:this.type,shouldAutoLink:this.options.shouldAutoLink},new e4({key:n
scripts discovered: 60, fetched: 60
```

## First-party API route literals
```text
"/api/bug-reports"
"/api/bug-reports/desktop"
"/api/coding-agent/sessions"
"/api/early_access_features/?token="
"/api/me"
"/api/product_tours/?token="
"/api/surveys/?token="
"/api/web_experiments/?token="
"/images/cta/arena-api.webp"
"/leaderboard/agent/work/visual-arts-design"
"/leaderboard/code/webdev/reference-based-design"
"/leaderboard/image-edit/commercial-design"
"/leaderboard/image-edit/multi-image-edit/commercial-design"
"/leaderboard/image/image-edit/multi-image-commercial-design"
"/leaderboard/image/image-edit/single-image-commercial-design"
"/leaderboard/image/text-to-image/commercial-design"
"/leaderboard/text-to-image/commercial-design"
"/nextjs-api"
"/nextjs-api/autoeval/release-banner"
"/nextjs-api/bootstrap-user"
"/nextjs-api/model-catalog"
"/nextjs-api/resend-verification"
"/nextjs-api/reset-password/change"
"/nextjs-api/reset-password/confirm"
"/nextjs-api/reset-password/request"
"/nextjs-api/sign-in/email"
"/nextjs-api/sign-in/google/one-tap"
"/nextjs-api/sign-in/google/popup-complete"
"/nextjs-api/sign-up/magic-link"
"/nextjs-api/stream/create-chat"
"/settings/connectors"
```
