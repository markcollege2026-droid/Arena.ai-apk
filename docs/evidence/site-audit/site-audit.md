# Live site audit

Run: https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/52983920914
UTC: 2026-12-31 14:44:00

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
| oauth-google | 200 | https://accounts.google.com/o/oauth2/v2/auth?response_type=code&client_id=example.invalid&redirect_uri=https%3A%2F%2Farena.ai%2F | https://accounts.google.com/signin/oauth/error?authError=Cg9pbnZhbGlkX3JlcXVlc3QSIU1pc3NpbmcgcmVxdWlyZWQgcGFyYW1ldGVyOiBzY29wZRo3aHR0cHM6Ly9kZXZlbG9wZXJzLmdvb2dsZS5jb20vaWRlbnRpdHkvcHJvdG9jb2xzL29hdXRoMiCQAw&flowName=GeneralOAuthFlow&client_id=example.invalid&as=S-1154058576%3A1798728185155656&aes=AYsA2T1t8YatoJsXRk2psKE3xII0 |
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
 items-center justify-center px-4 py-10 text-sm",children:s}),i[0]=s,i[1]=r):r=i[1],r}function x(e){return e.access===r.CONNECTOR_TOOL_ACCESS.WRITE}function b(e){return e.access===r.CONNECTOR_TOOL_ACCESS.READ}e.s(["f",0,function(e){let r,a,o,c,m,h,y=(0,n.c)(37),{slug:v}=e,w=(0,u.r)("conne
!0,i&&l("failed")}))}let u=setTimeout(()=>{i=!0,r||l(o())},3e5);Y=a,window.addEventListener("focus",c)}(e,async()=>{let{connectors:t}=await O.mutateAsync();return t.some(t=>t.slug===e&&"connected"===t.authStatus)})},l[0]=w,l[1]=_,l[2]=v,l[3]=N,l[4]=O,l[5]=j,l[6]=S,l[7]=e):e=l[7],l[8]!==w||
",0,h,"I",0,u,"L",0,g])},842392,e=>{"use strict";var t=e.i(11851);e.s(["W",0,function(e,n){t.analytics.capture({action:"connector_connect_completed",params:{slug:e,outcome:n}})},"w",0,function(e){t.analytics.capture({action:"connector_connect_started",params:{slug:e}})},"x",0,function(e){
"],["zoom","communication"]]);function A(e){return P.get(e)??"other"}function F(e){return[...e].sort((e,t)=>(0,r.resolveConnectorExploreCardLabel)(e).localeCompare((0,r.resolveConnectorExploreCardLabel)(t)))}var I=e.i(381247),z=e.i(237759),D=e.i(107249);function B(e,t){let n=t.trim().toLo
"connector_prompt_clicked",params:{prompt_id:e,connector_slug:n,source:"landing"}})},"N",0,function(e,n){t.analytics.capture({action:"connector_toggled",params:{slug:e,enabled:n}})},"D",0,function(e){return 0===e.len
"span",{className:I,children:(0,t.jsx)(B,{})})]}):(0,t.jsxs)("button",{type:"button","aria-label":X("row.connectLabel",{connector:s.GITHUB_BRAND_NAME}),"aria-busy":y,disabled:y,onClick:V,className:(0,A.c)("group/connector-row text-start disabled:cursor-not-allowed disabled:opacity-50",k),
()=>{E.current||(E.current=!0,h(u.linkToken),(0,v.W)(u.slug,"failed"),f(u.slug),(0,g.f)(m("linkLoadFailed"),void 0,{id:"connector-link-load-failed",duration:1/0,closeButton:!0}))},d[13]=f,d[14]=h,d[15]=u.linkToken,d[16]=u.slug,d[17]=m,d[18]=l):l=d[18];let R=l;return d[19]!==O||d[20]!==R||
(0,n.c)(12),{onClick:u}=e,p=(0,c.r)("connectors.menu");return d[0]!==p?(r=p("viewAll"),d[0]=p,d[1]=r):r=d[1],d[2]===Symbol.for("react.memo_cache_sentinel")?(a=(0,A.c)(k,"text-text-primary text-sm"),d[2]=a):a
(751961);function r(e){return e.ipCountry}e.s(["f",0,function(){let e,a=(0,t.c)(3),o=(0,i.x)(r),s=!0===(0,n.M)("disable-connectors-russia");return a[0]!==s||a[1]!==o?(e=s&&o?.toUpperCase()==="RU",a[0]=s,a[1]=o,a[2]=e):e=a[2],!e}])},559074,e=>{"use strict";var t=e.i(461226),n=e.i(143189),i=
(O)return(0,t.jsx)(O,{width:S,height:S,className:(0,a.c)("overflow-visible",k),"aria-hidden":!0});let T=r.f,R=i.GENERIC_CONNECTOR_FALLBACK_ICON,L=(0,a.c)("text-text-tertiary opacity-70",k);return w[10]!==T||w[11]!==S||w[12]!==R||w[13]!==L?(v=(0,t.jsx)(T,{icon:R,width:S,height:S,className:
)(),J=(0,C.y)(),G=(0,m.$)("md")&&!W,H=(0,d.c)(L);A[0]!==$||A[1]!==K||A[2]!==q||A[3]!==W?(e=(0,R.e)($,{isDesktopApp:W,hasConnectors:K,hasOfflineModels:q}),A[0]=$,A[1]=K,A[2]=q,A[3]=W,A[4]=e):e=A[4];let V=e,X=(0,g.x)(),Q=function(e){let[t,n]=(0,h.useState)(+!!e),[i,r]=(0,h.useState)(e);retur
)(e),authStatus:t}))]},r.buildFeaturedConnectorMenuItems=function(e,t,r){var n;let i=new Map((e??[]).map(e=>[e.slug,e.authStatus])),s=new Map((r??[]).map(e=>[e.slug,e]));return[...(n=a.map(([e,t])=>({slug:e,
)(f,m,h);w[2]!==_||w[3]!==E?(x=()=>{_||E||(c?Promise.resolve():u??=e.A(634493).then(e=>{for(let t of(c=e.getThemedThesvgConnectorIcon,d))t()},e=>{u=null,(0,s.logBrowserWarn)("ConnectorIcon: failed to load connector icon marks",{error:String(e)})}))},b=[_,E],w[2]=_,w[3]=E,w[4]=x,w[5]=b):(x
),b=e.i(880932),y=e.i(239071),v=e.i(20403),w=e.i(395458),N=e.i(685818),j=e.i(248455),C=e.i(842392);function S(e){return`connector-status:${e}`}function k(e){var t;return"object"!=typeof e||null==e||"string"!=typeof e.slug?null:"string"!=typeof e.authStatus||"connected"!==(t=e.authStatus)&
),{disconnectGithub:y,isDisconnecting:v}=(0,eD.f)(),j=(0,eI.H)(),N=(0,eU.f)(),E=(0,k.r)("coding.configMenu"),w=(0,k.r)("connectors.row");_[0]!==N||_[1]!==j?(e=()=>{eC.analytics.capture({action:"coding_github_connect_clicked",params:{surface:"config_menu"}}),j.mutate(void 0,{onError:e=>(0,e
).split("_")[0]??"";return i.has(t)?r.CONNECTOR_TOOL_ACCESS.READ:r.CONNECTOR_TOOL_ACCESS.WRITE},r.CONNECTOR_TOOL_ACCESS={READ:"read",WRITE:"write"};let i=new Set(["browse","check","count","describe","download","export","fetch","find","get","inspect","list","lookup","
):u=d[17],u},"l",0,function(e){let t,r,s,a,m,h,g,p,x,b=(0,n.c)(40),{slug:y}=e;b[0]!==e.displayName||b[1]!==y?(t=(0,i.getConnectorLabel)(y,e.displayName),b[0]=e.displayName,b[1]=y,b[2]=t):t=b[2];let v=t,w=(0,l.t)(),N=w.data;b[3]!==e.authStatus||b[4]!==y||b[5]!==N?(r=null==N?e.authStatus:N.
,(e,t,r)=>{"use strict";Object.defineProperty(r,"__esModule",{value:!0}),r.getConnectorDescription=function(e,t){let r=t?.trim();return r||(n[e]??"Connect this app to use its tools in Agent chats.")};let n={airtable:"Build and query flexible datab
,...null==u.triggerAddress?{}:{triggerAddress:u.triggerAddress}}:null,productMode:u.productMode,feedbackType:"check_in",connectorsEnabled:!0===u.connectorsEnabled,rubricsEnabled:!0===u.rubricsEnabled,rubricsArm:u.rubricsArm??null,rubricsVersion:u.rubricsVersion??null,pinnedModel:u.pinnedMo
,i[0]=e,i[1]=a,i[2]=t,i[3]=n):(t=i[2],n=i[3]),(0,p.useEffect)(t,n)}function ed(){let e,n,i,a,o,l=(0,r.c)(10),c=(0,h.r)("connectors.exploreDialog");return l[0]!==c?(e=c("title"),l[0]=c,l[1]=e):e=l[1],l[2]!==c?(n=c("description"),l[2]=c,l[3]=n):n=l[3],l[4]!==e||l[5]!==n?(i=(0,t.jsx)(s.p,{tit
,l=e.i(190609),c=e.i(277602),d=e.i(137345),u=e.i(859673);function p(e){let r,a,i,o,l=(0,n.c)(9),{status:d}=e,u=(0,c.r)("connectors.githubOutageNotice");return(0,s.shouldShowGithubOutageBanner)(d.indicator)?(l[0]!==u?(r=u("label"),l[0]=u,l[1]=r):r=l[1],l[2]!==u?(a=u.rich("message",{link:m})
,l[12]=s):(o=l[11],s=l[12]),(0,i.useEffect)(o,s),null}function _(e){let r,a,o,s,l,c,d=(0,n.c)(25),{link:u}=e,m=(0,y.r)("connectors.errors"),h=(0,x.c)(j),f=(0,x.c)(A),_=(0,x.c)(S),{mutateAsync:T}=(0,b.z)(),E=(0,i.useRef)(!1);d[0]!==f||d[1]!==h||d[2]!==_||d[3]!==u.linkToken||d[4]!==u.slug||d
,t){return e.length===t.length&&e.every((e,r)=>e===t[r])}Object.defineProperty(r,"__esModule",{value:!0}),r.MAX_ENABLED_CONNECTORS_PER_TURN=void 0,r.parseEnabledConnectorsState=function(e){let t="object"==typeof e&&null!==e?e:{};return{enabledSlugs:n(t.enabledSlugs),acknowledgedSlugs:n(t.a
-x-4 data-[state=unchecked]:translate-x-0"})})]}):(0,t.jsxs)("button",{type:"button","aria-label":I("row.connectLabel",{connector:s.GITHUB_BRAND_NAME}),disabled:w,onClick:()=>v("connector"),className:"hover:bg-surface-tertiary flex w-full items-center gap-2 px-3 py-2 text-start transition
.GITHUB_BRAND_NAME}),(0,t.jsx)("span",{className:I,children:(0,t.jsx)("span",{className:"text-text-tertiary group-hover/connector-row:text-text-primary shrink-0 text-xs",children:X(y?"row.connecting":"row.connect")})})]}),h[6]=R,h[7]=x,h[8]=S,h[9]=V,h[10]=E,h[11]=b,h[12]=C,h[13]=y,h[14]=U
.isNewConnectorSlug)(l)?(0,t.jsx)(y.f,{variant:"info",size:"small",className:"shrink-0 leading-3",children:u("newBadge")}):null,o[2]=l,o[3]=u,o[4]=i):i=o[4],o[5]!==a||o[6]!==i?
.linkToken)},h={"https://ah-api-factory-usw2.factorymerge.com":"https://ah-cdn.factorymerge.com/initialize.js","https://connectors-api.factory.ai":"https://ah-cdn.factorymerge.com/initialize.js"},f=function(e){var t,n,a,l,f,p,g,y,v,b,x,w,_,k,C,S=r({},e),A=(n=(t={src:function(){if(null!=S&&
.useRef)(null);l[0]!==g||l[1]!==f||l[2]!==d?(e=()=>{let e=e=>{var t;if("object"!=typeof(t=e.data)||null===t||t.type!==H.CONNECTOR_AUTH_MESSAGE_TYPE)return;if(!(0,P.f)(e.origin)){w.current||(w.current=!0,(0,p.logBrowserError)("Connector auth message rejected for unexpected origin",void 0,{
.x)(U),u=(0,g.x)(g.d),d=(0,l.a)();if(o[0]!==e||o[1]!==c)n=(0,p.P)((0,r.f)({queryKey:[O,"tools",c,e],queryFn:()=>G(`/api/connectors/${encodeURIComponent(e)}/tools`,z),staleTime:3e5,select:e=>e.tools})),o[0]=e,o[1]=c,o[2]=n;else n=o[2];o[3]!==d||o[4]!==n?(i={...n,enabled:d},o[3]=d,o[4]=n,o[5
0,eI.$)(),m=(0,eL.o)(tC),h=l||u;return r[0]!==d||r[1]!==c||r[2]!==o||r[3]!==m||r[4]!==i?(s=e=>{c?(o(i.prompt,e),m()):d("connector")},r[0]=d,r[1]=c,r[2]=o,r[3]=m,r[4]=i,r[5]=s):s=r[5],r[6]!==i||r[7]!==h||r[8]!==s?(a=(0,t.jsx)(tE,{suggestion:i,disabled:h,onClick:s}),r[6]=i,r[7]=h,r[8]=s,r[9
0,n.isFeaturedCodingGithubSlug)(e.slug);function eh(){let e,n,i,s,o,c,d,f,m,x,g,b=(0,r.c)(25),v=(0,h.r)("shell.settings.connectors"),[_,S]=(0,p.useState)("");return b[0]!==v?(e=v("searchLabel"),b[0]=v,b[1]=e):e=b[1],b[2]!==e?(n=(0,t.jsx)("span",{className:"sr-only",children:e}),b[2]=e,b[3]
0,t.jsx)(eo.f,{}),(0,t.jsx)(O.f,{}),Q?(0,t.jsx)(tT.f,{}):null,e6?(0,t.jsx)(el.f,{header:(0,t.jsx)(ep.f,{inHomepage:!0}),connectorsEnabled:Q,hero:n4}):(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)("div",{className:"md:absolute md:inset-x-0 md:top-0 md:z-20",children:(0,t.jsx)(ep.f,{inHomepage:
5]=m):(d=C[24],m=C[25]),(0,h.useEffect)(d,m),C[26]!==q||C[27]!==P||C[28]!==$||C[29]!==F?(v=(0,R.e)(q,{isDesktopApp:F,hasConnectors:P,hasOfflineModels:$}),C[26]=q,C[27]=P,C[28]=$,C[29]=F,C[30]=v):v=C[30];let Q=v,[Y,Z]=(0,h.useState)(!1),ee=L&&O&&P,et=ee&&(B===_.e||A&&!X&&"connectors"===Q);C
8);function w(e){return e.close}function N(e){return e.open}function j(e){return e.isOpen}function C(e){return e.dismissConnectorOverlays}var S=e.i(177341),k=e.i(204160),_=e.i(699341);let E=(0,m.c)("border-border-medium group relative flex w-full items-center gap-2.5 self-stretch rounded-
:E}=(0,j.f)(),C=(0,u.o)(G),U=(0,u.o)(P),R=(0,u.o)(O),z=(0,M.c)(L),F=!x&&null!=_.data,H=b?"opacity-50":void 0,X=(0,c.r)("connectors");h[2]!==v||h[3]!==z||h[4]!==b?(i=()=>{z(),v(b?"session_connector":"connector")},h[2]=v,h[3]=z,h[4]=b,h[5]=i):i=h[5];let V=i;return h[6]!==R||h[7]!==x||h[8]!==
:R}),P=v.z.object({connectors:N.z.array(L)}),A=v.z.object({slug:w.z.string(),displayName:w.z.string(),description:w.z.string(),logoUrl:w.z.string().url().optional(),authStatus:R}),F=v.z.obj
:e=d[0],e}e.s(["f",0,function(){let e,r,a,o=(0,n.c)(1);return(null===(r=(0,i.useRef)(null)).current&&(r.current=Symbol("connectors-runtime")),a=r.current,(0,i.useEffect)(()=>(V.push(a),$(),()=>{let e=V.indexOf(a);-1!==e&&(V.splice(e,1),$())}),[a]),(0,i.useSyncExternalStore)(G,()=>V[0]===a,
:f,noResults:m}=e,h=void 0===u?"row":u,g=void 0===d?"":d,p=(0,I.t)();if(l[0]!==f||l[1]!==p.data){let e=(0,r.buildViewAllConnectorsModalItems)(p.data);i=f?e.filter(f):e,l[0]=f,l[1]=p.data,l[2]=i}else i=l[2];let x=i;l[3]!==x||l[4]!==g?(s=B(x,g),l[3]=x,l[4]=g,l[5]=s):s=l[5];let b=s;if(0===b.l
:h}=(0,x.f)(),g=(0,v.c)(C),S=(0,y.o)(j),k=(0,y.o)(N),_=(0,y.o)(w);a[2]!==d||a[3]!==g||a[4]!==l?(r=()=>{g(),d(l?"session_connector":"connector")},a[2]=d,a[3]=g,a[4]=l,a[5]=r):r=a[5];let E=r;return a[6]!==_||a[7]!==S||a[8]!==k?(i=()=>S?_():k(),a[6]=_,a[7]=S,a[8]=k,a[9]=i):i=a[9],a[10]!==u||
:l=c[12],l)}function M(e){let i,l,u,d,f,h,p,x,b,y,v,w,N,j,C,k,_,E,O,T,R,P=(0,n.c)(103),{sessionSurface:z}=e,M=(0,g.r)("connectors.exploreDialog"),U=(T=(0,n.c)(2),R=(0,g.r)("connectors.exploreDialog"),T[0]!==R?(O=e=>{switch(e){case"all":return R("allCategories");case"productivity":return R
:m,needsSignIn:u},o[6]=f,o[7]=m,o[8]=u,o[9]=a):a=o[9],a},"V",0,function(){let e,n,r,s=(0,t.c)(8),o=(0,a.d)(),l=(0,x.r)("connectors.errors"),c=(0,x.r)("shell.deploymentRefresh");return s[0]!==l||s[1]!==c?(e=(e,t)=>{if(e instanceof f.r){(0,f.m)(),b.c.info(c("message"));return}(0,d.logBrowser
:n=a[3],a[4]!==e?(i=(0,t.jsx)(z.j,{section:"notifications",legacyTitle:e,children:n}),a[4]=e,a[5]=i):i=a[5],i},"SettingsConnectorsPane",0,ed,"SettingsNotificationsPane",0,el,"SettingsPage",0,function(){let e,n=(0,r.c)(6),a=(0,h.r)("shell.settings"),s=(0,z.A)(),o=(0,c.f)(),l=(0,en.Q)(),d=!0
:w.z.string().min(1)}),B=v.z.object({success:j.z.literal(!0)});class q extends Error{constructor(e){super(e),this.name="ConnectorRequestError"}}async function G(e,t,n){let r=await fetch(e,{credentials:"same-origin",...n});if(409===r.status&&(0,f.e)(r))throw new f.r(r.status);if(!r.ok)thro
;v(e);let{authUrl:n,linkToken:r}=await G(`/api/connectors/${encodeURIComponent(e)}/link-token`,D,{method:"POST"});if(!_)return void N({slug:e,linkToken:r});let i=await (t=(0,m.$)(),"function"!=typeof t?.onExternalOpen
=(0,E.c)(ee),w=(0,E.c)(Z),N=(0,E.c)(X),j=(0,x.r)("connectors.errors"),S=(0,x.r)("connectors.desktopConnect"),k=(0,x.r)("shell.deploymentRefresh"),_=(0,c.f)(),O=V();l[0]!==w||l[1]!==_||l[2]!==v||l[3]!==N||l[4]!==O||l[5]!==j||l[6]!==S?(e=async e=>{let t
=M.slug?(o=(0,r.isFeaturedCodingGithubSlug)(M.slug),K[2]=M.slug,K[3]=o):o=K[3];let X=o,Z=X?Y:J,ee=X?Y.label:(0,r.resolveConnectorExploreCardLabel)(M),et=X&&V,en=(0,g.r)("connectors"),er=H&&!X?(0,t.jsx)("button",{type:"button","aria-label":en("exploreCard.viewDetails",{connector:ee}),onCli
>e.connectors})),a[0]=o,a[1]=n;else n=a[1];return a[2]!==c||a[3]!==n?(i={...n,enabled:c},a[2]=c,a[3]=n,a[4]=i):i=a[4],(0,s.f)(i)},"S",0,function(e){let n,i,a,o=(0,t.c)(10),c
>eV.current?.click(),maxSizeLabel:ta("maxFileSize",{size:s.MAX_AGENT_UPLOAD_BYTES/1048576}),disabled:tO,isDragActive:e0,connectorsEnabled:Q,openRequested:nV,onOpenRequestHandled:nX}),(0,t.jsx)(L.f,{value:"work"}),tb&&!tS?(0,t.jsx)(R,{value:t_,onChange:tv,disabled:tO,className:tr?"max-md:ma
CLIENT_INTERACTION_FIELD]:v,clientPlatform:(0,i.clientPlatformFromUserAgent)(navigator.userAgent),...q.length>0?{enabledConnectors:q}:{},...tg?{modelId:tg}:{}})}),c(t.ok?"success":"error"),ef.Q.milestone(m,"create_response_headers"),n=ef.Q.startPhase(m,"create_json"),!t.ok){let e=await (0,
CONNECTOR_TOOL_ACCESS=void 0,r.humanizeConnectorToolName=function(e){return n(e).replace(/_/g," ").trim().replace(/\b\w/g,e=>e.toUpperCase())},r.classifyConnectorToolAccess=function(e){let t=n(e.toLowerCase()
Error)("Connector disconnect failed",e,{connector_slug:t,connector_flow:"disconnect"}),(0,h.f)(l("disconnectFailed"))},s[0]=l,s[1]=c,s[2]=e):e=s[2],s[3]!==o?(n=async()=>{await o.invalidateQueries({queryKey:T})},s[3]=o,s[4]=n):
Item(n(e));if(null==i)return null;let r=JSON.parse(i);if("object"!=typeof r||null==r)return null;return(0,t.parseEnabledConnectorsState)(r)}catch{return null}}let r=(0,e.i(491117).$)((e,r)=>{let o=t=>{e(t);var i=r().userId,o={enabledSlugs:r().enabledSlugs,acknowledgedSlugs:r().acknowledged
K),c=(0,l.a)()&&(e?.enabled??!0);if(a[0]!==o)n=(0,p.P)((0,r.f)({queryKey:[...T,o],queryFn:async()=>{let e=await G("/api/connectors/status",P);return _(o,e.connectors),e},placeholderData:()=>(function(e){if(null==e)return null;try{let t=window.localStorage.getItem(S(e));if(null==t)return nu
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,t])},535401,e=>{"use strict";var t
Please report this to https://github.com/markedjs/marked.`,e){let e="<p>An error occurred:</p><pre>"+dl(n.message+"",!0)+"</pre>";return t?Promise.resolve(e):e}if(t)return Promise.reject(n);throw n}}}
STATUS.CONNECTED,{connect:v,isPending:w}=(0,d.$)(),y=(0,u.o)(g),A=(0,u.o)(b),N=(0,u.o)(f),k=!x&&null!=_.data,I=(0,c.r)("connectors");return m[0]!==N||m[1]!==v||m[2]!==x||m[3]!==y||m[4]!==w||m[5]!==A||m[6]!==I?(e=x?(0,t.jsxs)("div",{className:"flex w-full items-center gap-2 px-3 py-2",child
[1.2]",children:s}),c[4]=s,c[5]=a):a=c[5],c[6]!==r||c[7]!==i?(o=(0,t.jsx)("div",{className:"mt-2",children:(0,t.jsx)(G,{connectors:i,...r})}),c[6]=r,c[7]=i,c[8]=o):o=c[8],c[9]!==a||c[10]!==o||c[11]!==s?(l=(0,t.jsxs)("section",{"aria-label":s,children:[a,o]}),c[9]=a,c[10]=o,c[11]=s,c[12]=l)
[13]=o,d[14]=l):l=d[14],l}function D(){let e,r,a,i,o,l=(0,n.c)(13),{isCodingSession:d}=(0,v.F)(),u=(0,C.f)(),p=(0,c.r)("connectors.github");return l[0]!==p?(e=p("togglePanel"),l[0]=p,l[1]=e):e=l[1],l[2]!==p?(r=p("togglePanel"),l[2]=p,l[3]=r):r=l[3],l[4]!==d||l[5]!==r?(a=(0,t.jsx)(w.H,{labe
[2]!==u||c[3]!==d?(t=u===d?p:(0,a.d)(d),c[1]=p,c[2]=u,c[3]=d,c[4]=t):t=c[4];let i=t;c[5]!==i?(r=i.slice(0,n.MAX_ENABLED_CONNECTORS_PER_TURN),c[5]=i,c[6]=r):r=c[6],l=r}return l}],568422);var l=e.i(239961),c=e.i(581904);let d={agentic_chat_submit:3e4,chat_submit:15e3,review_feedback:15e3},u=
[35]=ee,K[36]=Q,K[37]=e,K[38]=n):n=K[38],n}if(er){let e,n,r,i,s;return K[39]!==ee||K[40]!==en?(e=en("row.connectLabel",{connector:ee}),K[39]=ee,K[40]=en,K[41]=e):e=K[41],K[42]!==Z.isConnecting?(n=Z.isConnecting?(0,t.jsx)(h.f,{className:"size-4 animate-spin","aria-hidden":"true"}):(0,t.jsx
]!==E||h[11]!==b||h[12]!==C||h[13]!==y||h[14]!==U||h[15]!==H||h[16]!==X?(o=x?(0,t.jsxs)("div",{className:(0,A.c)("group/connector-row",k,H,b&&"cursor-not-allowed"),children:[(0,t.jsx)(N.E,{slug:r.FEATURED_CODING_GITHUB_SLUG,size:N.r,className:"shrink-0"}),(0,t.jsx)("span",{className:"text
],a[2]===Symbol.for("react.memo_cache_sentinel")?(n=(0,t.jsx)(ed,{}),a[2]=n):n=a[2],a[3]!==e?(i=(0,t.jsx)(z.j,{section:"connectors",legacyTitle:e,children:n}),a[3]=e,a[4]=i):i=a[4],i):null},"DesktopSettingsPage",0,function(){let e,n,i,a=(0,r.c)(7),s=(0,h.r)("shell.settings"),o=(0,z.A)(),l=
],c}function k(e){return{detail:e.detail,problem_type:e.problem_type??null}}function C(){}function S(e){return e.dismissConnectorOverlays}function A(e){return e.clearConnecting}function j(e){return e.clearPendingLink}function T(){let e,i,r=(0,n.c)(4),a=(0,x.c)(L);return 0===a.length?null:
]=L,d[10]=o):o=d[10];let O=o;d[11]!==u.slug?(s=e=>{(0,p.logBrowserError)("Merge embedded Link validation error",void 0,{connector_slug:u.slug,connector_flow:"link_validation",connector_link_validation_errors:e.map(k)})},d[11]=u.slug,d[12]=s):s=d[12];let N=s;d[13]!==f||d[14]!==h||d[15]!==u
]=e,m[18]=r,m[19]=a,m[20]=s,m[21]=o):o=m[21],o}return m[22]===Symbol.for("react.memo_cache_sentinel")?(r=(0,A.c)("group/connector-row",k),m[22]=r):r=m[22],m[23]!==h.slug?(a=(0,t.jsx)(N.E,{slug:h.slug,size:N.r,className:"shrink-0"}),m[23]=h.slug,m[24]=a):a=m[24],m[25]!==f.label||m[26]!==h.
]}),o[5]=a,o[6]=i,o[7]=s):s=o[7],s}function E(e){let r,a,i,s,o,l,d,u,p,m=(0,n.c)(57),{item:h}=e,f=(0,w.l)(h),b=(0,c.r)("connectors.row");if(!f.connected&&!f.unusable){let e,n,r,a,i,s,o;m[0]!==f.label||m[1]!==b?(e=b("connectLabel",{connector:f.label}),m[0]=f.label,m[1]=b,m[2]=e):e=m[2];let 
ain p-3 sm:p-4",children:es?(0,t.jsxs)("div",{className:"space-y-6",children:["all"===J?(0,t.jsx)(K,{title:M("popular"),connectors:er,...p}):null,ea.map(e=>(0,t.jsx)(K,{title:U(e.category),connectors:e.connectors,...p},e.category))]}):0===ei.length?(0,t.jsx)("p",{className:"text-text-terti
ame:y,children:[v,_]}),P[99]=y,P[100]=v,P[101]=_,P[102]=E):E=P[102],E)}function $(e){return{category:e.category,count:e.connectors.length}}let U="bg-surface-primary flex flex-col gap-0 overflow-hidden p-0 sm:p-0";function H(e){return e.preventDefault()}function V(e){return e.preventDefault
ary flex h-full items-center justify-center px-4 py-10 text-sm",children:M("noResults")}):(0,t.jsx)(G,{connectors:ei,...p})}),P[86]=p,P[87]=U,P[88]=ei,P[89]=er,P[90]=ea,P[91]=J,P[92]=es,P[93]=M,P[94]=k):k=P[94],P[95]!==b||P[96]!==C||P[97]!==k?(_=(0,t.jsxs)("div",{className
ate)("featured"),[J,Y]=(0,D.useState)("all"),[X,Z]=(0,D.useState)(null),ee=(0,I.t)();P[0]!==ee.data?(i=(0,r.buildViewAllConnectorsModalItems)(ee.data),P[0]=ee.data,P[1]=i):i=P[1];let et=i;if(P[2]!==et)l=L.flatMap(e=>{let t=F(et.filter(t=>A(t.slug)===e));return t.length>0?[{category:e,conne
connector_auth_reject_reason:"origin_mismatch",messageOrigin:e.origin}));return}let n="string"==typeof e.data.connectorSlug?e.data.connectorSlug:null;if(!0!==e.data.success){null!=n&&((0,p.logBrowserError)("Connector OAuth callback reported failure",void 0,{connector_slug:n,conne
ction(e){let g,p,x,b,y,v,w,N,j,C,S,k,_,E,O,T,R,L,P,A,F,I,z,D=(0,n.c)(65),{item:B,categoryLabel:q,onBack:G}=e,K=(0,u.r)("connectors"),M=(0,m.l)(B);D[0]!==B?(g=(0,r.resolveConnectorExploreCardLabel)(B),D[0]=B,D[1]=g):g=D[1];let $=g;D[2]!==B.description||D[3]!==B.slug?(p=(0,i.getConnectorDesc
ctor_flow:"desktop_browser_open"}),(0,C.W)(e,"failed"),(0,h.f)(j("connectFailed"));return}(0,d.logBrowserInfo)("Connector connect opened Merge in the default browser from the desktop app",{connector_slug:e}),b.c.info(S("openedTitle"),{description:S("openedDescription")}),function(
ctors:t}]:[]}),P[2]=et,P[3]=l;else l=P[3];let en=l;P[4]!==et?(u=r.FEATURED_CONNECTOR_SLUGS.flatMap(e=>et.filter(t=>t.slug===e)).slice(0,6),P[4]=et,P[5]=u):u=P[5];let er=u;if(P[6]!==et||P[7]!==H||P[8]!==J){let e;P[10]!==J?(e=e=>"all"===J||A(e.sl
e,onSettled:n,onError:W},s[5]=e,s[6]=n,s[7]=r):r=s[7],(0,i.f)(r)}function W(e){e instanceof f.r||(0,d.logBrowserError)("Connector account sync failed",e,{connector_flow:"sync_accounts"})}function Q(){return G("/api/connectors/sync",P,{method:"POST"})}function J(e){return e.userId}let Y=nu
e=>"disconnected"!==e.authStatus&&!t.has(e.slug)&&!h(e.slug)).sort((e,t)=>n(e.slug).localeCompare(n(t.slug)))}r.GENERIC_CONNECTOR_FALLBACK_ICON="mdi:connection";let m={google_drive:"Drive",google_docs:"Docs",google_calendar:"Calendar",google_slides:"Slides",google_sheets:"Sheets"}},333351
eady:y,error:v}=f(t);l[5]!==v||l[6]!==m?(r=()=>{null!=v&&((0,p.logBrowserError)("Merge embedded Link failed to load",v,{connector_link_reject_reason:"script_load_failed",connector_link_error_type:v.type,connector_link_error_message:v.message||null,connector_link_error_filename:v.filename|
ect({connectors:N.z.array(A)}),I=v.z.object({name:w.z.string(),label:w.z.string(),description:w.z.string(),access:y.z.enum([n.CONNECTOR_TOOL_ACCESS.READ,n.CONNECTOR_TOOL_ACCES
eneral","general"],["notifications","notifications"],["desktop","desktop"],["keyboard-shortcuts","desktop"],["connectors","connectors"],["offline-models","offlineModels"]]);t.s(["e",0,n,"a",0,s,"i",0,"settings-section","K",0,{general:"general",notifications:"notifications",deskto
ent){if(E.current=!0,h(u.linkToken),!e){(0,v.W)(u.slug,"exited"),f(u.slug),T().catch(C);return}_(),T().then(e=>{let t=e.connectors.some(e=>e.slug===u.slug&&"connected"===e.authStatus);(0,v.W)(u.slug,t?"connected":"failed")}).catch(()=>(0,v.W)(u.slug,"failed")).finally(()=>f(u.slug))}},d[0]
every(e=>n.utm[e]===_[e])&&n.clicks.join(",")===f.join(",")))return null;let v=null!=y&&(y===c.hostname.toLowerCase()||"accounts.google.com"===y||i.some(e=>y===e||y.endsWith(`.${e}`))),k=v&&g?.search.includes("__cf_chl_")===!0;if(v)if(k&&m)u="challenge_obscured";else{if(null!=n)return null;u=k?"cha
e}`);return i.data}function K(e){return e.userId}let M=e=>(0,p.P)((0,r.f)({queryKey:[O,"catalog",e],queryFn:()=>G("/api/connectors",F),staleTime:3e5,refetchOnWindowFocus:!0,select:e=>e.connectors}));function $(e){return e.userId}function U(e){return e.userId}function H(e){return e.userId}f
f.label||m[33]!==f.unusable||m[34]!==b?(s=f.unusable?(0,t.jsx)("button",{type:"button","aria-label":b("reconnectLabel",{connector:f.label}),disabled:f.isDisconnecting||f.isMintingLink||!f.authVerified,onClick:f.handleReconnect,className:"text-text-tertiary hover:text-text-primary shrink-0
fflineModels?"offlineModels":null:"notifications"===t?"notifications":"desktop"===t?e.isDesktopApp?"desktop":"general":"connectors"===t&&e.hasConnectors?"connectors":"general"},"R",0,function(){let t=(0,n.f)(),e=(0,i.f)();return!!t&&(!e||"function"==typeof(0,o.$)()?.onOpenSettings)},"W",0,
focus-visible:pointer-events-auto focus-visible:opacity-100 disabled:cursor-not-allowed disabled:opacity-50 group-hover/connector-row:pointer-events-auto group-hover/connector-row:opacity-100 [@media(hover:none)]:pointer-events-auto [@media(hover:none)]:opacity-100";function S(e){let a,i,
formFromUserAgent)(navigator.userAgent),timezone:Intl.DateTimeFormat().resolvedOptions().timeZone,...q.length>0?{enabledConnectors:q}:{},...tg?{modelId:tg}:{},...tb&&"automatic"!==t_?{harnessId:t_}:{}})})}catch(e){throw o("error"),e}finally{d?.(s)}return o(s.ok?"success":"error"),ef.Q.mile
gle:M.toggleEnabled,disabled:!M.authVerified})]}):(0,t.jsxs)("button",{type:"button","aria-label":K("row.connectLabel",{connector:$}),"aria-busy":M.isConnecting,disabled:M.isMintingLink,onClick:M.handleConnect,className:h,children:[M.isConnecting?(0,t.jsx)(c.f,{className:"size-3.5 animate
gment,{children:[m,h]}),v[19]=m,v[20]=h,v[21]=f):f=v[21],f}e.s(["f",0,function(e){let r,i,s,o=(0,n.c)(10);if(o[0]!==e?({connectorsEnabled:r,...i}=e,o[0]=e,o[1]=r,o[2]=i):(r=o[1],i=o[2]),!r){let e,n,r;if(o[3]!==i){let{sessionSurface:t,...n}=i;e=n,o[3]=i,o[4]=e}else e=o[4];return o[5]===Symb
grid-cols-3",children:r}),s[7]=r,s[8]=i):i=s[8],i}function K(e){let r,i,s,a,o,l,c=(0,n.c)(13);return(c[0]!==e?({title:s,connectors:i,...r}=e,c[0]=e,c[1]=r,c[2]=i,c[3]=s):(r=c[1],i=c[2],s=c[3]),0===i.length)?null:(c[4]!==s?(a=(0,t.jsx)("h3",{className:"text-text-tertiary text-start text-sm 
gth?{}:{has_connectors_enabled:!0,enabled_connector_count:e.length,enabled_connector_slugs:[...e]}}])},245678,e=>{"use strict";var t=e.i(753580);function n(e){return`agent-enabled-connectors:${e}`}function i(e){if(null==e)return null;try{let i=
href:D.NOTIFICATION_SETTINGS_ROUTE,icon:g.f},...j?[{id:"desktop",href:I.DESKTOP_SETTINGS_ROUTE,icon:b.f}]:[],...A?[{id:"connectors",href:R.e,icon:y.f}]:[],...T?[{id:"offlineModels",href:R.a,icon:v.f}]:[]].map(e=>u?(0,t.jsx)(s,{icon:e.icon,label:E(e.id),active:e.id===d,onClick:()=>u(e.id)},
i(461226),n=e.i(247370),r=e.i(277602);e.s(["f",0,function(){let e,i=(0,t.c)(3),{isCodingSession:s}=(0,n.F)(),a=(0,r.r)("connectors.github");return i[0]!==s||i[1]!==a?(e=a(s?"lockedInCodingSession":"lockedOutsideCodingSession"),i[0]=s,i[1]=a,i[2]=e):e=i[2],e}])},137345,443590,859673,e=>{"us
i=m[11],m[12]!==i?(s=(0,t.jsx)("span",{className:I,children:(0,t.jsx)("span",{className:"text-text-tertiary group-hover/connector-row:text-text-primary shrink-0 text-xs",children:i})}),m[12]=i,m[13]=s):s=m[13],m[14]!==f.handleConnect||m[15]!==f.isConnecting||m[16]!==f.isMintingLink||m[17]
i=o[12],i}function tA(e){let s,a,r,i,o,l,c,d,u,m,h,f,p=(0,n.c)(23),{onSelect:g,disabled:x}=e,b=void 0!==x&&x,_=(0,k.r)("connectors.promptSuggestions"),[y,v]=(0,E.useState)(!1),j=(0,tS.r)();p[0]!==j?(s=()=>{j()},a=[j],p[0]=j,p[1]=s,p[2]=a):(s=p[1],a=p[2]),(0,E.useEffect)(s,a),p[3]===Symbol.
ine-none focus-visible:ring-2"}):null,ei=X?null:(0,t.jsx)("button",{type:"button","aria-label":en("row.reconnectLabel",{connector:ee}),disabled:J.isDisconnecting||J.isMintingLink||!J.authVerified,onClick:J.handleReconnect,className:"text-text-tertiary hover:text-text-primary body-xs relat
int overflow-hidden rounded-xl border px-4 py-1",children:(0,t.jsx)(o.c,{showAppIconBadge:!0})}),n[0]=e):e=n[0],e}e.s(["ConnectorSettingsPage",0,function(){let e,n,i,a=(0,r.c)(5),s=(0,h.r)("shell.settings"),o=(0,z.A)(),l=(0,z.b)();return(ec(!1!==o&&(!0!==o||l)?null:F.SETTINGS_ROUTE),!0===o
ion f(){let e=await m(),t={mediation:"required",identity:{context:"signin",mode:"active",providers:[{configURL:"https://accounts.google.com/gsi/fedcm/config/active.json",clientId:"899073161779-tneq1jnh66s8kfvckhedkhp8kvkj8lnp.apps.googleusercontent.com",nonce:e.hashed,fields:["name","email","pictur
ise(e=>{let r=t.onExternalOpenResult?.(t=>{r?.(),e(t)});window.location.assign(n)}));if(w(e),!i){(0,d.logBrowserError)("Connector connect could not open Merge in the default browser from the desktop app",new q("The desktop shell could not open the default browser"),{connector_slug:e,conne
iv",{className:"flex w-full flex-col",children:[o,l]}),h[21]=o,h[22]=l,h[23]=m):m=h[23],m}function L(e){return e.dismissConnectorOverlays}function O(e){return e.close}function P(e){return e.open}function G(e){return e.isOpen}var z=e.i(747417),F=e.i(838657);function H(e){let r,a,i,s,o,l,d=
jsx)(S.f,{}),"notifications"===V&&(0,t.jsx)(N.SettingsNotificationsPane,{}),"desktop"===V&&(0,t.jsx)(I.L,{settings:J}),"connectors"===V&&(0,t.jsx)(N.SettingsConnectorsPane,{}),"offlineModels"===V&&(0,t.jsx)(j.SettingsOfflineModelsPane,{})]}):null,A[16]=J,A[17]=V,A[18]=b):b=A[18];let en=b;i
l!=y||t))return;w.F.setState({pickSent:!0});let n=[...x,...h];g({action:"picked",steps:(0,i.pickGettingStartedSteps)(n,{connectorsOff:!v})})},u[6]=y,u[7]=v,u[8]=b,u[9]=E,u[10]=g,u[11]=h,u[12]=x,u[13]=f,u[14]=c):c=u[14],u[15]!==y||u[16]!==v||u[17]!==b||u[18]!==j||u[19]!==E||u[20]!==g||u[21]
l:{slug:e.slug,authStatus:e.authStatus}}function _(e,t){if(null!=e)try{window.localStorage.setItem(S(e),JSON.stringify({connectors:t}))}catch{}}var E=e.i(245678);let O="connectors",T=[O,"status"],R=y.z.enum(["connected","disconnected","unusable"]),L=v.z.object({slug:w.z.string(),authStatus
lation_report_opened","survey sent"]),k=new Set(["chat_input_started","composer_below_viewport","composer_mode_select","connector_prompt_clicked","edit_image_attach_result","edit_video_attach_result","homepage_cta_click","homepage_section_click","homepage_section_view","model_selected","m
ll;let n=JSON.parse(t);if("object"!=typeof n||null==n)return null;let r=n.connectors;if(!Array.isArray(r))return null;return{connectors:r.map(k).filter(e=>null!=e)}}catch{return null}})(o)??void 0,staleTime:3e5,refetchOnWindowFocus:!0,select:e=
lug,e.authStatus]));return[...l.map(([e,r])=>{let n=m[e]??r;return{slug:e,displayName:n,description:(0,i.getConnectorDescription)(e),authStatus:t.get(e)??"disconnected"}}),...f(e,c).map(({slug:e,authStatus:t})=>({slug:e,displayName:p(e),description:(0,i.getConnectorDescription
lug}function F(e){return"connected"===e.authStatus}function B(e){return e.clearConnecting}function z(e){return e.dismissConnectorOverlays}function K(e){return e.hydrated}function U(e){return e.syncConnected}let V=[],X=new Set;function $(){for(let e of X)e()}function G(e){return X.add(e),(
m[56],p}var M=e.i(245678),j=e.i(343465),C=e.i(188231);function B(){let e,r,a,i,o,l,d=(0,n.c)(15),u=(0,C.f)(),p=(0,c.r)("connectors.row");return d[0]!==p?(e=p("connectLabel",{connector:s.GITHUB_BRAND_NAME}),d[0]=p,d[1]=e):e=d[1],d[2]!==p?(r=p("connectLabel",{connector:s.GITHUB_BRAND_NAME}),
ma,description:n.z.string()})},777062,(e,t,r)=>{"use strict";Object.defineProperty(r,"__esModule",{value:!0}),r.GENERIC_CONNECTOR_FALLBACK_ICON=r.FEATURED_CONNECTOR_SLUGS=r.FEATURED_CODING_GITHUB_SLUG=void 0,r.isNewConnectorSlug=function(e){return u.has(e)},r.isFeaturedCodingGithubSlug=h,
n e!==i&&(r(e),e&&n(t+1)),t}(null!==V);A[5]!==B||A[6]!==V?(i=()=>{"connectors"===V&&B()},A[5]=B,A[6]=V,A[7]=i):i=A[7];let Y=i;(0,c.f)(Y),A[8]!==H?(o=e=>{H&&e.preventDefault()},A[8]=H,A[9]=o):o=A[9];let Z=o;A[10]!==H?(f=e=>{if(H)return vo
nceof i}n.RunStatusUnavailableError=i},607925,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.CONNECTOR_AUTH_MESSAGE_TYPE=void 0,n.CONNECTOR_AUTH_MESSAGE_TYPE="connector-auth"},143189,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.terri
ncludes(t))];return i(a,e.acknowledgedSlugs)&&i(s,e.enabledSlugs)?e:{enabledSlugs:s,acknowledgedSlugs:a}},r.MAX_ENABLED_CONNECTORS_PER_TURN=50},163002,(e,t,r)=>{"use strict";function n(e){let t=e.indexOf("__");return -1===t?e:e.slice(t+2)}Object.defineProperty(r,"__esModule",{value:!0}),r.
none disabled:opacity-50";function tE(e){let s,a,r,i,o,l,c=(0,n.c)(17),{suggestion:d,disabled:u,onClick:m}=e,h=(0,k.r)("connectors.promptSuggestions");return c[0]===Symbol.for("react.memo_cache_sentinel")?(s=(0,S.c)(tg.c,tk),c[0]=s):s=c[0],c[1]!==m||c[2]!==d.id||c[3]!==d.slug?(a=e=>{(0,ty.
ody-sm truncate font-medium leading-[1.2]",children:ee}),K[8]=ee,K[9]=d):d=K[9],K[10]!==M.slug||K[11]!==en?(f=(0,r.isNewConnectorSlug)(M.slug)?(0,t.jsx)(u.f,{variant:"info",size:"small",className:"shrink-0 bg-[#BFE1FE] leading-3 text-[#127FDD]",children:en("row.newBadge")}):null,K[10]=M.sl
on"],["gmail","Gmail"],["linear","Linear"],["google_calendar","Google Calendar"]],o=new Set(a.map(([e])=>e));r.FEATURED_CONNECTOR_SLUGS=s.map(([e])=>e);let l=[...s,["google_slides","Google Slides"],["google_sheets","Google Sheets"],["dropbox","Dropbox"],["vercel","Vercel"],["supabase","Su
open}function tI(e){let s,a,r,i,o=(0,n.c)(13),{suggestion:l,onSelect:c,disabled:d}=e,u=l.slug;o[0]!==l.slug?(s=(0,tp.getConnectorLabel)(l.slug),o[0]=l.slug,o[1]=s):s=o[1],o[2]!==l.slug||o[3]!==s?(a={slug:u,displayName:s,description:"",authStatus:"disconnected"},o[2]=l.slug,o[3]=s,o[4]=a):
or:n},l[13]=e,l[14]=n,l[15]=r):r=l[15];let T=(0,i.f)(r);l[16]!==T||l[17]!==y||l[18]!==p?(s=e=>{p?y("agent-mode-connector-connect"):((0,C.w)(e),T.mutate(e))},l[16]=T,l[17]=y,l[18]=p,l[19]=s):s=l[19];let R=s;return l[20]!==R||l[21]!==T.isPending?(a={connect:R,mutate:R,isPending:T.i
p:"desktop",connectors:"connectors",offlineModels:"offline-models"},"g",0,i,"j",0,function(t){return t===e.DESKTOP_SETTINGS_PATH||t.startsWith(`${e.DESKTOP_SETTINGS_PATH}/`)},"W",0,function(t){r
ped((0,o.b)(n,e),t))}],740012)},333644,t=>{"use strict";var e=t.i(664063);let s="/settings/offline-models",n="/settings/connectors",i={general:e.DESKTOP_SETTINGS_PATH,notifications:e.NOTIFICATION_SETTINGS_PATH,desktop:e.DESKTOP_SETTINGS_TAB_PATH,connectors:n,offlineModels:s},r=new Map([["g
r.getConnectorLabel=p,r.resolveConnectorExploreCardLabel=function(e){let t=m[e.slug];return t||p(e.slug,e.displayName)},r.buildViewAllConnectorsModalItems=function(e){let t=new Map((e??[]).map(e=>[e.s
rError)("Connector link token request failed",e,{connector_slug:t,connector_flow:"link_token"}),(0,C.W)(t,"failed"),(0,h.f)(j("connectFailed"))},l[8]=w,l[9]=y,l[10]=j,l[11]=k,l[12]=n):n=l[12],l[13]!==e||l[14]!==n?(r={mutationFn:e,onErr
rtLink}function Z(e){return e.clearConnecting}function ee(e){return e.markConnecting}async function et(e){await G(`/api/connectors/${encodeURIComponent(e)}`,B,{method:"DELETE"})}e.s(["L",0,O,"N",0,function(){let e,n,r,s,a,l=(0,t.c)(23),p=(0,g.x)(g.k),{setLocation:y}=(0,o.useLoginModal)(),v
rubrics-v4":a(t.z.enum(["control","treatment-1"])),"agentic-rubrics-v5":a(t.z.enum(["control","treatment-1"])),"disable-connectors-russia":a(n.z.boolean())},i=o.z.object(l).parse({});e.s(["Q",0,i,"p",0,l,"k",0,function(e){return null!=e&&"control"!==e}])},792489,11518,e=>{"use strict";var 
s,o=(0,n.c)(8),{slug:l,label:d}=e,u=(0,c.r)("connectors.row");return o[0]!==d?(a=(0,t.jsx)("span",{className:"text-text-primary min-w-0 truncate text-sm",children:d}),o[0]=d,o[1]=a):a=o[1],o[2]!==l||o[3]!==u?(i=(0,r
sConnecting,c=f.isMintingLink,d=f.handleConnect;return m[3]===Symbol.for("react.memo_cache_sentinel")?(n=(0,A.c)("group/connector-row text-start disabled:cursor-not-allowed disabled:opacity-50",k),m[3]=n):n=m[3],m[4]!==h.slug?(r=(0,t.jsx)(N.E,{slug:h.slug,size:N.r,className:"shrink-0"}),m
shrink-0 items-center gap-2",children:M.unusable?(0,t.jsx)("button",{type:"button","aria-label":K("row.reconnectLabel",{connector:$}),disabled:M.isDisconnecting||M.isMintingLink||!M.authVerified,onClick:M.handleReconnect,className:h,children:K("row.reconnect")}):M.connected?(0,t.jsxs)(t.F
size:"md",ariaLabel:X("github.togglePanel")})]})]}):b?(0,t.jsxs)("div",{"aria-disabled":"true",className:(0,A.c)("group/connector-row cursor-not-allowed",k,H),children:[(0,t.jsx)(N.E,{slug:r.FEATURED_CODING_GITHUB_SLUG,size:N.r,className:"shrink-0"}),(0,t.jsx)("span",{className:"text-text
ssName:Q,children:[er,i]}),K[53]=er,K[54]=Q,K[55]=i,K[56]=s):s=K[56],s}K[57]!==ee||K[58]!==en?(e=en("row.connectLabel",{connector:ee}),K[57]=ee,K[58]=en,K[59]=e):e=K[59];let o=Z.isConnecting,l=Z.isMintingLink,c=Z.handleConnect;return K[60]!==Q?(n=(0,m.c)(Q,"cursor-pointer disabled:cursor-
stringify(o))}catch{}};return{enabledSlugs:[],acknowledgedSlugs:[],userId:null,hydrated:!1,overlayDismissNonce:0,dismissConnectorOverlays:()=>e({overlayDismissNonce:r().overlayDismissNonce+1}),connectingSlugs:[],markConnecting:t=>{r().connectingSlugs.includes(t)||e({connectingSlugs:[...r(
t i,o,l,c,u,d=(0,n.c)(18),{label:f,enabled:g,onToggle:p,size:x,ariaLabel:b,disabled:y}=e,v=void 0===x?"sm":x,w=(0,a.r)("connectors.row");d[0]!==b||d[1]!==f||d[2]!==w?(i=b??w("toggleLabel",{connector:f}),d[0]=b,d[1]=f,d[2]=w,d[3]=i):i=d[3];let N=m[v],j=y&&"cursor-not-allowed opacity-50";d[4
t.analytics.capture({action:"connector_disconnected",params:{slug:e}})},"R",0,function(){t.analytics.capture({action:"connector_explore_opened",params:{}})},"E",0,function(){t.analytics.capture({action:"connector_menu_opened",params:{}})},"m",0,function(e,n){t.analytics.capture({action:
ta,s=c,g=(0,n.c)(4),_=s?.includeFeaturedCodingGithub,x=(0,V.M)(),g[0]!==x.data||g[1]!==_||g[2]!==i?(b=(0,r.buildFeaturedConnectorMenuItems)(i,{includeFeaturedCodingGithub:_},x.data),g[0]=x.data,g[1]=_,g[2]=i,g[3]=b):b=g[3],b),{exploreOpen:N,setExploreOpen:k}=function(){let e,t,r,a,i,s=(0,
te({pendingComposerRequest:{path:m.o,from:ee,action:{kind:"add_menu"}}}),et.push(m.o));return;case"connect_tool":ei?es("connectors"):et.push(o.e);return;case"leaderboard":W.includes(e)||X({action:"step_done",step:e}),et.push("/leaderboard");return}})(e),"data-step":e,"data-done":a,classNam
ter gap-1",children:[d,f,S]}),K[16]=S,K[17]=d,K[18]=f,K[19]=R):R=K[19],K[20]!==M.description||K[21]!==M.slug?(L=(0,i.getConnectorDescription)(M.slug,M.description),K[20]=M.description,K[21]=M.slug,K[22]=L):L=K[22],K[23]!==L?(P=(0,t.jsx)("p",{lang:"en",className:"text-text-tertiary body-xs
unction V(){let e,n,r,s=(0,t.c)(8),o=(0,a.d)(),l=(0,g.x)(J);return s[0]!==o||s[1]!==l?(e=e=>{_(l,e.connectors),o.setQueryData([...T,l],e)},s[0]=o,s[1]=l,s[2]=e):e=s[2],s[3]!==o?(n=async()=>{await o.invalidateQueries({queryKey:T})},s[3]=o,s[4]=n):n=s[4],s[5]!==e||s[6]!=
werCase();return""===n?[...e]:e.filter(e=>`${(0,r.resolveConnectorExploreCardLabel)(e)} ${(0,i.getConnectorDescription)(e.slug,e.description)}`.toLowerCase().includes(n))}let q=["featured","all"];function G(e){let r,i,s=(0,n.c)(9),{connectors:a,sessionSurface:o,onSel
window.location.search).get("settings"))??(0,_.W)(K);if(null===e)return void H(null);let t=(0,R.e)(e,{isDesktopApp:F,hasConnectors:P,hasOfflineModels:$});if(G(),null===t)return;let n=_.g[t];B!==n&&U.push(n)},m=[q,G,P,L,$,F,A,X,B,U,H,K],C[12]=q,C[13]=G,C[14]=P,C[15]=L,C[16]=$,C[17]=F,C[18]=
{(0,C.W)(t,"failed"),(0,f.m)(),b.c.info(k("message"));return}if(e instanceof u.P&&401===e.status){(0,d.logBrowserInfo)("Connector link token request needs a sign-in",{connector_slug:t,connector_flow:"link_token"}),(0,C.W)(t,"failed"),y("agent-mode-connector-connect");return}(0,d.logBrowse
|null,connector_link_browser_online:"u"<typeof navigator?null:navigator.onLine}),m())},a=[v,m],l[5]=v,l[6]=m,l[7]=r,l[8]=a):(r=l[7],a=l[8]),(0,i.useEffect)(r,a);let b=(0,i.use
```

## Connector hand-off / window.open references
```text
,0,function(e){let n,i,a,o=(0,t.c)(10),c=(0,g.x)(U),u=(0,g.x)(g.d),d=(0,l.a)();if(o[0]!==e||o[1]!==c)n=(0,p.P)((0,r.f)({queryKey:[O,"tools",c,e],queryFn:()=>G(`/api/connectors/${encodeURIComponent(e)}/tools`,z),staleTime:3e5,select:e=>e.tools})),o[0]=e,o[1]=c,o[2]=n;else n=o[2];o[3]!==d||o[4]!==n?(i={...n,enabled:d},o[3]=d,o[4]=n,o[5]=i):i=o[5];let{data:f,isError:m}=(0,s.f
,function(){let e,n,i=(0,t.c)(3),s=(0,f.a)();return i[0]===Symbol.for("react.memo_cache_sentinel")?(e=(0,x.P)((0,a.f)({queryKey:[k,"connection"],queryFn:()=>_("/api/coding/github/connection",r.CodingGithubConnectionSchema),staleTime:3e5})),i[0]=e):e=i[0],i[1]!==s?(n={...e,enabled:s},i[1]=s,i[2]=n):n=i[2],(0,c.f)(n)},"o",0,function(){let e,n,i,a,l,c,u=(0,t.c)(11),d=(0,f
0,function(e){let n,i,a=(0,t.c)(5),o=(0,g.x)(K),c=(0,l.a)()&&(e?.enabled??!0);if(a[0]!==o)n=(0,p.P)((0,r.f)({queryKey:[...T,o],queryFn:async()=>{let e=await G("/api/connectors/status",P);return _(o,e.connectors),e},placeholderData:()=>(function(e){if(null==e)return null;try{let t=window.localStorage.getItem(S(e));if(null==t)return null;let n=JSON.parse(t);if("object"!=type
;e2(async()=>{let t,n=()=>{};ef.Q.milestone(m,"create_request_started");let c=ef.Q.startPhase(m,"create_request"),u=ef.Q.sendTiming(m);try{if(t=await (0,no.f)("/api/coding-agent/sessions",{method:"POST",headers:{"Content-Type":"application/json"},credentials:"same-origin",body:JSON.stringify({repoId:eM,repoOwner:e,repoName:a,baseBranch:tj,message:_,...p.length>0?{uploa
TED&&C.getState().open()},o[2]=c,o[3]=s):s=o[3],o[4]!==i||o[5]!==s?(a={mutationFn:i,onSuccess:s},o[4]=i,o[5]=s,o[6]=a):a=o[6],(0,l.f)(a)}function R(){return T("/api/coding/github/connect/start")}async function L(){let e=await fetch("/api/coding/github/disconnect",{method:"POST",credentials:"same-origin"});if(!e.ok)throw new n.CodingAgentRequestError(`Disconnect failed 
[7],(0,i.f)(r)}function W(e){e instanceof f.r||(0,d.logBrowserError)("Connector account sync failed",e,{connector_flow:"sync_accounts"})}function Q(){return G("/api/connectors/sync",P,{method:"POST"})}function J(e){return e.userId}let Y=null;function X(e){return e.startLink}function Z(e){return e.clearConnecting}function ee(e){return e.markConnecting}async function et(e){a
_sentinel")?(e=(0,x.P)((0,s.f)({queryKey:[k,"repos"],queryFn:({pageParam:e})=>{let t;return _((t=new URLSearchParams({limit:String(100)}),e&&t.set("cursor",e),`/api/coding/github/repos?${t.toString()}`),r.CodingGithubReposResponseSchema)},initialPageParam:void 0,getNextPageParam:e=>e.hasNextPage?e.nextCursor??void 0:void 0,staleTime:3e5,retry:!1})),u[0]=e):e=u[0],u[1]!
am:t})=>{let n;return null==e?{branches:[],nextCursor:null,hasNextPage:!1}:_((n=new URLSearchParams({repoId:String(e),limit:String(100)}),t&&n.set("cursor",t),`/api/coding/github/branches?${n.toString()}`),r.CodingGithubBranchesResponseSchema)},initialPageParam:void 0,getNextPageParam:e=>e.hasNextPage?e.nextCursor??void 0:void 0,enabled:null!=e,staleTime:3e5})),v[0]=e,
ing(),description:w.z.string(),access:y.z.enum([n.CONNECTOR_TOOL_ACCESS.READ,n.CONNECTOR_TOOL_ACCESS.WRITE])}),z=v.z.object({tools:N.z.array(I)}),D=v.z.object({authUrl:w.z.string().url(),linkToken:w.z.string().min(1)}),B=v.z.object({success:j.z.literal(!0)});class q extends Error{constructor(e){super(e),this.name="ConnectorRequestError"}}async function G(e,t,n){let
nnect"),k=(0,x.r)("shell.deploymentRefresh"),_=(0,c.f)(),O=V();l[0]!==w||l[1]!==_||l[2]!==v||l[3]!==N||l[4]!==O||l[5]!==j||l[6]!==S?(e=async e=>{let t;v(e);let{authUrl:n,linkToken:r}=await G(`/api/connectors/${encodeURIComponent(e)}/link-token`,D,{method:"POST"});if(!_)return void N({slug:e,linkToken:r});let i=await (t=(0,m.$)(),"function"!=typeof t?.onExternalOpen
ogle/popup-complete","D",0,function(){let e=Math.max(0,window.screenX+(window.outerWidth-500)/2),t=Math.max(0,window.screenY+(window.outerHeight-650)/2);return window.open("about:blank","arena-google-sign-in",`popup,width=500,height=650,left=${e},top=${t}`)},"E",0,function(e){return new Promise(t=>{let n=new BroadcastChannel("arena-google-sign-in-popup"),r=()=>{clearIn
on failed. Please try again.","failed"):new n.GithubOAuthError("GitHub connection failed","failedWithoutReason")))};if(window.addEventListener("message",c),!(i=window.open(t,"github-oauth"))){l(),r(new n.GithubOAuthError("Couldn't open GitHub. Allow pop-ups for this site and try again.","popupBlocked"));return}s=setInterval(()=>{(!i||i.closed)&&setTimeout(()=>{o(()=>e(
ss)throw new q(`Unexpected response shape: ${e}`);return i.data}function K(e){return e.userId}let M=e=>(0,p.P)((0,r.f)({queryKey:[O,"catalog",e],queryFn:()=>G("/api/connectors",F),staleTime:3e5,refetchOnWindowFocus:!0,select:e=>e.connectors}));function $(e){return e.userId}function U(e){return e.userId}function H(e){return e.userId}function V(){let e,n,r,s=(0,t.c)(8),o=(0,
tor.commands.extendMarkRange(t.type.name)),t.openOnClick){var s,l;let n=oC(e.state,t.type.name),r=null!=(s=i.href)?s:n.href,a=null!=(l=i.target)?l:n.target;r&&(window.open(r,a),o=!0)}return o}}}))),this.options.linkOnPaste&&r.push((n={editor:this.editor,defaultProtocol:this.options.defaultProtocol,type:this.type,shouldAutoLink:this.options.shouldAutoLink},new e4({key:n
wait G(`/api/connectors/${encodeURIComponent(e)}`,B,{method:"DELETE"})}e.s(["L",0,O,"N",0,function(){let e,n,r,s,a,l=(0,t.c)(23),p=(0,g.x)(g.k),{setLocation:y}=(0,o.useLoginModal)(),v=(0,E.c)(ee),w=(0,E.c)(Z),N=(0,E.c)(X),j
y",0,function(){let e,n,i=(0,t.c)(3),s=(0,f.a)();return i[0]===Symbol.for("react.memo_cache_sentinel")?(e=(0,x.P)((0,a.f)({queryKey:[k,"status"],queryFn:()=>_("/api/coding/github/status",r.CodingGithubStatusResponseSchema),staleTime:3e5})),i[0]=e):e=i[0],i[1]!==s?(n={...e,enabled:s},i[1]=s,i[2]=n):n=i[2],(0,c.f)(n)},"H",0,function(){return T("/api/coding/github/connect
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
"/images/cta/arena-api-ga.webp"
"/images/cta/arena-api.webp"
"/leaderboard/agent/work/visual-arts-design"
"/leaderboard/code/webdev/reference-based-design"
"/leaderboard/image-edit/commercial-design"
"/leaderboard/image-edit/multi-image-edit/commercial-design"
"/leaderboard/image/image-edit/multi-image-commercial-design"
"/leaderboard/image/image-edit/single-image-commercial-design"
"/leaderboard/image/text-to-image/commercial-design"
"/leaderboard/text-to-image/commercial-design"
"/nextjs-api/auto-modality"
"/nextjs-api/autoeval/release-banner"
"/nextjs-api/bootstrap-user"
"/nextjs-api/desktop/min-version"
"/nextjs-api/model-catalog"
"/nextjs-api/resend-verification"
"/nextjs-api/reset-password/confirm"
"/nextjs-api/reset-password/request"
"/nextjs-api/sign-in/email"
"/nextjs-api/sign-in/google/one-tap"
"/nextjs-api/sign-in/google/popup-complete"
"/nextjs-api/sign-up/magic-link"
"/nextjs-api/stream/create-chat"
"/nextjs-api/stream/create-evaluation"
"/settings/connectors"
"/videos/cta/arena-api-ga.mp4"
```
