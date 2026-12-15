# Live site audit

Run: https://github.com/markcollege2026-droid/Arena.ai-apk/actions/runs/49635775035
UTC: 2026-12-15 20:10:11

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
| oauth-google | 200 | https://accounts.google.com/o/oauth2/v2/auth?response_type=code&client_id=example.invalid&redirect_uri=https%3A%2F%2Farena.ai%2F | https://accounts.google.com/signin/oauth/error?authError=Cg9pbnZhbGlkX3JlcXVlc3QSIU1pc3NpbmcgcmVxdWlyZWQgcGFyYW1ldGVyOiBzY29wZRo3aHR0cHM6Ly9kZXZlbG9wZXJzLmdvb2dsZS5jb20vaWRlbnRpdHkvcHJvdG9jb2xzL29hdXRoMiCQAw&flowName=GeneralOAuthFlow&client_id=example.invalid&as=S1561500264%3A1797365333503616&aes=AYsA2T1t8YatoJsXRk2psKE3xII0 |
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
 items-center gap-1",children:[g,w]}),R[13]=g,R[14]=w,R[15]=v):v=R[15],R[16]!==F.description||R[17]!==F.slug?(C=(0,i.getConnectorDescription)(F.slug,F.description),R[16]=F.description,R[17]=F.slug,R[18]=C):C=R[18],R[19]!==C?(N=(0,t.jsx)("p",{lang:"en",className:"text-text-tertiary body-xs
 tp:if(ea)return(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)(D.f,{}),(0,t.jsx)(A.f,{header:(0,t.jsx)(T.f,{inHomepage:!0}),connectorsEnabled:b,hero:(0,t.jsx)(tr,{evaluationFormProps:em,textAreaRef:w,fileInputRef:S,layout:"homepageHero"})})]});return(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)(D
!0,i&&l("failed")}))}let u=setTimeout(()=>{i=!0,r||l(s())},3e5);Q=a,window.addEventListener("focus",c)}(e,async()=>{let{connectors:t}=await _.mutateAsync();return t.some(t=>t.slug===e&&"connected"===t.authStatus)})},p[0]=v,p[1]=P,p[2]=w,p[3]=C,p[4]=_,p[5]=S,p[6]=k,p[7]=e):e=p[7],p[8]!==v||
"connector_prompt_clicked",params:{prompt_id:e,connector_slug:n,source:"landing"}})},"N",0,function(e,n){t.analytics.capture({action:"connector_toggled",params:{slug:e,enabled:n}})},"D",0,function(e){return 0===e.len
"span",{className:k,children:(0,t.jsx)(j,{})})]}):(0,t.jsxs)("button",{type:"button","aria-label":X("row.connectLabel",{connector:s.GITHUB_BRAND_NAME}),"aria-busy":T,disabled:T,onClick:V,className:(0,y.c)("group/connector-row text-start disabled:cursor-not-allowed disabled:opacity-50",N),
()=>{M.current||(M.current=!0,h(u.linkToken),(0,y.W)(u.slug,"failed"),p(u.slug),(0,g.f)(m("linkLoadFailed"),void 0,{id:"connector-link-load-failed",duration:1/0,closeButton:!0}))},d[13]=p,d[14]=h,d[15]=u.linkToken,d[16]=u.slug,d[17]=m,d[18]=l):l=d[18];let P=l;return d[19]!==$||d[20]!==P||
(0,n.c)(12),{onClick:u}=e,p=(0,c.r)("connectors.menu");return d[0]!==p?(r=p("viewAll"),d[0]=p,d[1]=r):r=d[1],d[2]===Symbol.for("react.memo_cache_sentinel")?(a=(0,y.c)(N,"text-text-primary text-sm"),d[2]=a):a
(_)return(0,t.jsx)(_,{width:k,height:k,className:(0,a.c)("overflow-visible",E),"aria-hidden":!0});let O=r.f,R=i.GENERIC_CONNECTOR_FALLBACK_ICON,F=(0,a.c)("text-text-tertiary opacity-70",E);return v[10]!==O||v[11]!==k||v[12]!==R||v[13]!==F?(w=(0,t.jsx)(O,{icon:R,width:k,height:k,className:
)(),F=(0,M.y)(),B=(0,f.$)("md")&&!D,$=(0,d.c)(z);j[0]!==O||j[1]!==A||j[2]!==P||j[3]!==D?(e=(0,I.e)(O,{isDesktopApp:D,hasConnectors:A,hasOfflineModels:P}),j[0]=O,j[1]=A,j[2]=P,j[3]=D,j[4]=e):e=j[4];let U=e;j[5]!==R||j[6]!==U?(i=()=>{"connectors"===U&&R()},j[5]=R,j[6]=U,j[7]=i):i=j[7];let K=
)(8),s=(0,o.d)(),l=(0,g.x)(H);return a[0]!==s||a[1]!==l?(e=e=>{E(l,e.connectors),s.setQueryData([..._,l],e)},a[0]=s,a[1]=l,a[2]=e):e=a[2],a[3]!==s?(n=async()=>{await s.invalidateQueries({queryKey:_})},a[3]=s,a[4]=n):n=a[4],a[5]!==e||a[6]!=
)(e),authStatus:t}))]},n.buildFeaturedConnectorMenuItems=function(e,t,n){var o;let r=new Map((e??[]).map(e=>[e.slug,e.authStatus])),l=new Map((n??[]).map(e=>[e.slug,e]));return[...(o=i.map(([e,t])=>({slug:e,
)(p,m,b);v[2]!==j||v[3]!==P?(u=()=>{j||P||(f?Promise.resolve():h??=e.A(774349).then(e=>{for(let t of(f=e.getThemedThesvgConnectorIcon,g))t()},e=>{h=null,(0,o.logBrowserWarn)("ConnectorIcon: failed to load connector icon marks",{error:String(e)})}))},y=[j,P],v[2]=j,v[3]=P,v[4]=u,v[5]=y):(u
),b=e.i(880932),y=e.i(239071),x=e.i(20403),w=e.i(395458),v=e.i(685818),C=e.i(248455),N=e.i(505280);function S(e){return`connector-status:${e}`}function k(e){var t;return"object"!=typeof e||null==e||"string"!=typeof e.slug?null:"string"!=typeof e.authStatus||"connected"!==(t=e.authStatus)&
),{disconnectGithub:y,isDisconnecting:S}=(0,eA.f)(),j=(0,ey.H)(),k=(0,eT.f)(),w=(0,N.r)("coding.configMenu"),E=(0,N.r)("connectors.row");_[0]!==k||_[1]!==j?(e=()=>{e_.analytics.capture({action:"coding_github_connect_clicked",params:{surface:"config_menu"}}),j.mutate(void 0,{onError:e=>(0,e
):u=d[17],u},"l",0,function(e){let t,r,o,a,h,g,p,m,b,y=(0,n.c)(40),{slug:x}=e;y[0]!==e.displayName||y[1]!==x?(t=(0,i.getConnectorLabel)(x,e.displayName),y[0]=e.displayName,y[1]=x,y[2]=t):t=y[2];let w=t,v=(0,l.t)(),C=v.data;y[3]!==e.authStatus||y[4]!==x||y[5]!==C?(r=null==C?e.authStatus:C.
,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.getConnectorDescription=function(e,t){let n=t?.trim();return n||(o[e]??"Connect this app to use its tools in Agent chats.")};let o={airtable:"Build and query flexible datab
,l=e.i(519050),c=e.i(130113),d=e.i(488309),u=e.i(726021);function p(e){let r,a,i,o,l=(0,n.c)(9),{status:d}=e,u=(0,c.r)("connectors.githubOutageNotice");return(0,s.shouldShowGithubOutageBanner)(d.indicator)?(l[0]!==u?(r=u("label"),l[0]=u,l[1]=r):r=l[1],l[2]!==u?(a=u.rich("message",{link:m})
,l[12]=s):(o=l[11],s=l[12]),(0,i.useEffect)(o,s),null}function k(e){let n,r,o,s,l,c,d=(0,a.c)(25),{link:u}=e,m=(0,b.r)("connectors.errors"),h=(0,w.c)(A),p=(0,w.c)(T),k=(0,w.c)(_),{mutateAsync:L}=(0,v.z)(),M=(0,i.useRef)(!1);d[0]!==p||d[1]!==h||d[2]!==k||d[3]!==u.linkToken||d[4]!==u.slug||d
,n[0]=e,n[1]=i,n[2]=t,n[3]=s):(t=n[2],s=n[3]),(0,x.useEffect)(t,s)}function ed(){let e,s,n,i,l,o=(0,r.c)(10),c=(0,f.r)("connectors.exploreDialog");return o[0]!==c?(e=c("title"),o[0]=c,o[1]=e):e=o[1],o[2]!==c?(s=c("description"),o[2]=c,o[3]=s):s=o[3],o[4]!==e||o[5]!==s?(n=(0,t.jsx)(a.p,{tit
,shellClassName:B,children:e}),R[31]=$,R[32]=B,R[33]=e,R[34]=n):n=R[34],n}R[35]!==$||R[36]!==M?(e=M("row.connectLabel",{connector:$}),R[35]=$,R[36]=M,R[37]=e):e=R[37];let a=D.isConnecting,l=D.isMintingLink,c=D.handleConnect;return R[38]!==B?(n=(0,u.c)(B,"cursor-pointer disabled:cursor-not
,t){return e.length===t.length&&e.every((e,n)=>e===t[n])}Object.defineProperty(n,"__esModule",{value:!0}),n.MAX_ENABLED_CONNECTORS_PER_TURN=void 0,n.parseEnabledConnectorsState=function(e){let t="object"==typeof e&&null!==e?e:{};return{enabledSlugs:o(t.enabledSlugs),acknowledgedSlugs:o(t.a
-x-4 data-[state=unchecked]:translate-x-0"})})]}):(0,t.jsxs)("button",{type:"button","aria-label":I("row.connectLabel",{connector:s.GITHUB_BRAND_NAME}),disabled:w,onClick:()=>v("connector"),className:"hover:bg-surface-tertiary flex w-full items-center gap-2 px-3 py-2 text-start transition
.GITHUB_BRAND_NAME}),(0,t.jsx)("span",{className:k,children:(0,t.jsx)("span",{className:"text-text-tertiary group-hover/connector-row:text-text-primary shrink-0 text-xs",children:X(T?"row.connecting":"row.connect")})})]}),h[6]=G,h[7]=x,h[8]=M,h[9]=V,h[10]=B,h[11]=b,h[12]=U,h[13]=T,h[14]=P
.getConnectorDescription)(e),authStatus:t.get(e)??"disconnected"}}),...h(e,c).map(({slug:e,authStatus:t})=>({slug:e,displayName:f(e),description:(0,r.getConnectorDescription
.linkToken)},h={"https://ah-api-factory-usw2.factorymerge.com":"https://ah-cdn.factorymerge.com/initialize.js","https://connectors-api.factory.ai":"https://ah-cdn.factorymerge.com/initialize.js"},p=function(e){var t,a,r,l,p,f,g,b,y,v,w,x,k,S,C,_=n({},e),T=(a=(t={src:function(){if(null!=_&&
.useRef)(null);l[0]!==g||l[1]!==p||l[2]!==d?(e=()=>{let e=e=>{var t;if("object"!=typeof(t=e.data)||null===t||t.type!==O.CONNECTOR_AUTH_MESSAGE_TYPE)return;if(!(0,R.f)(e.origin)){x.current||(x.current=!0,(0,f.logBrowserError)("Connector auth message rejected for unexpected origin",void 0,{
0,ey.$)(),m=(0,ew.o)(t_),h=l||u;return r[0]!==d||r[1]!==c||r[2]!==o||r[3]!==m||r[4]!==i?(n=e=>{c?(o(i.prompt,e),m()):d("connector")},r[0]=d,r[1]=c,r[2]=o,r[3]=m,r[4]=i,r[5]=n):n=r[5],r[6]!==i||r[7]!==h||r[8]!==n?(a=(0,t.jsx)(tx,{suggestion:i,disabled:h,onClick:n}),r[6]=i,r[7]=h,r[8]=n,r[9
0,o.d)(),l=(0,m.r)("connectors.errors"),c=(0,m.r)("shell.deploymentRefresh");return a[0]!==l||a[1]!==c?(e=(e,t)=>{if(e instanceof d.r){(0,d.m)(),b.c.info(c("message"));return}(0,u.logBrowser
0,s.isFeaturedCodingGithubSlug)(e.slug);function ef(){let e,s,n,a,l,c,d,m,h,p,b,v=(0,r.c)(25),j=(0,f.r)("shell.settings.connectors"),[g,y]=(0,x.useState)("");return v[0]!==j?(e=j("searchLabel"),v[0]=j,v[1]=e):e=v[1],v[2]!==e?(s=(0,t.jsx)("span",{className:"sr-only",children:e}),v[2]=e,v[3]
5);function s(e){return e.close}function l(e){return e.open}function c(e){return e.isOpen}function u(e){return e.dismissConnectorOverlays}e.s(["f",0,function(e){let d,f,h,g,p=(0,t.c)(18);p[0]!==e?(d=void 0===e?{}:e,p[0]=e,p[1]=d):d=p[1];let{sessionSurface:m}=d,b=void 0!==m&&m,y=(0,i.A)(),
5]=f):(d=M[24],f=M[25]),(0,j.useEffect)(d,f),M[26]!==G||M[27]!==F||M[28]!==B||M[29]!==P?(g=(0,I.e)(G,{isDesktopApp:P,hasConnectors:F,hasOfflineModels:B}),M[26]=G,M[27]=F,M[28]=B,M[29]=P,M[30]=g):g=M[30];let Q=g,[Y,Z]=(0,j.useState)(!1),ee=z&&D&&F,et=ee&&($===_.e||A&&!X&&"connectors"===Q);M
:B}=(0,E.f)(),U=(0,u.o)(O),P=(0,u.o)(L),G=(0,u.o)(R),z=(0,S.c)(D),F=!x&&null!=_.data,H=b?"opacity-50":void 0,X=(0,c.r)("connectors");h[2]!==v||h[3]!==z||h[4]!==b?(i=()=>{z(),v(b?"session_connector":"connector")},h[2]=v,h[3]=z,h[4]=b,h[5]=i):i=h[5];let V=i;return h[6]!==G||h[7]!==x||h[8]!==
:N}=(0,r.f)(),S=(0,a.c)(u),k=(0,o.o)(c),E=(0,o.o)(l),j=(0,o.o)(s);p[2]!==w||p[3]!==S||p[4]!==b?(f=()=>{S(),w(b?"session_connector":"connector")},p[2]=w,p[3]=S,p[4]=b,p[5]=f):f=p[5];let P=f;return p[6]!==j||p[7]!==k||p[8]!==E?(h=()=>k?j():E(),p[6]=j,p[7]=k,p[8]=E,p[9]=h):h=p[9],p[10]!==x||
:O}),F=x.z.object({connectors:v.z.array(R)}),I=x.z.object({slug:w.z.string(),displayName:w.z.string(),description:w.z.string(),logoUrl:w.z.string().url().optional(),authStatus:O}),T=x.z.obj
:e=d[0],e}e.s(["f",0,function(){let e,n,r,o=(0,a.c)(1);return(null===(n=(0,i.useRef)(null)).current&&(n.current=Symbol("connectors-runtime")),r=n.current,(0,i.useEffect)(()=>(U.push(r),V(),()=>{let e=U.indexOf(r);-1!==e&&(U.splice(e,1),V())}),[r]),(0,i.useSyncExternalStore)(W,()=>U[0]===r,
:h,noResults:g}=e,p=void 0===d?"row":d,m=void 0===f?"":f,b=(0,v.t)();if(c[0]!==h||c[1]!==b.data){let e=(0,r.buildViewAllConnectorsModalItems)(b.data);o=h?e.filter(h):e,c[0]=h,c[1]=b.data,c[2]=o}else o=c[2];let y=o;if(c[3]!==y||c[4]!==m){let e;a=""===(e=m.trim().toLowerCase())?[...y]:y.filt
:s=i[3],i[4]!==e?(n=(0,t.jsx)(G.j,{section:"notifications",legacyTitle:e,children:s}),i[4]=e,i[5]=n):n=i[5],n},"SettingsConnectorsPane",0,ed,"SettingsNotificationsPane",0,eo,"SettingsPage",0,function(){let e,s=(0,r.c)(6),i=(0,f.r)("shell.settings"),a=(0,G.A)(),l=(0,c.f)(),o=(0,es.Q)(),d=!0
;w(e);let{authUrl:n,linkToken:r}=await q(`/api/connectors/${encodeURIComponent(e)}/link-token`,A,{method:"POST"});if(!P)return void C({slug:e,linkToken:r});let i=await (t=(0,f.$)(),"function"!=typeof t?.onExternalOpen
=(0,j.c)(J),v=(0,j.c)(V),C=(0,j.c)(W),S=(0,m.r)("connectors.errors"),k=(0,m.r)("connectors.desktopConnect"),E=(0,m.r)("shell.deploymentRefresh"),P=(0,l.f)(),_=K();p[0]!==v||p[1]!==P||p[2]!==w||p[3]!==C||p[4]!==_||p[5]!==S||p[6]!==k?(e=async e=>{let t
==F.slug?(a=(0,r.isFeaturedCodingGithubSlug)(F.slug),R[2]=F.slug,R[3]=a):a=R[3];let G=a,D=G?z:q,$=G?z.label:(0,r.resolveConnectorExploreCardLabel)(F),K=G&&A,M=(0,f.r)("connectors"),U=G?null:(0,t.jsx)("button",{type:"button","aria-label":M("row.reconnectLabel",{connector:$}),disabled:q.isD
>e.connectors})),a[0]=l,a[1]=r;else r=a[1];return a[2]!==c||a[3]!==r?(o={...r,enabled:c},a[2]=c,a[3]=r,a[4]=o):o=a[4],(0,i.f)(o)},"V",0,function(){let e,n,i,a=(0,t.c)(8),s=(
>eO.current?.click(),maxSizeLabel:e4("maxFileSize",{size:n.MAX_AGENT_UPLOAD_BYTES/1048576}),disabled:tb,isDragActive:eG,connectorsEnabled:D}),(0,t.jsx)(P.f,{value:"work"}),tt&&!tl?(0,t.jsx)(T,{value:ti,onChange:to,disabled:tb}):null]}),rightActions:(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx
CLIENT_INTERACTION_FIELD]:e,clientPlatform:(0,r.clientPlatformFromUserAgent)(navigator.userAgent),...U.length>0?{enabledConnectors:U}:{},...e9?{modelId:e9}:{}})}),c(t.ok?"success":"error"),eo.Q.milestone(h,"create_response_headers"),s=eo.Q.startPhase(h,"create_json"),!t.ok){let e=await (0,
Error)("Connector disconnect failed",e,{connector_slug:t,connector_flow:"disconnect"}),(0,h.f)(l("disconnectFailed"))},a[0]=l,a[1]=c,a[2]=e):e=a[2],a[3]!==s?(n=async()=>{await s.invalidateQueries({queryKey:_})},a[3]=s,a[4]=n):
Item(n(e));if(null==o)return null;let r=JSON.parse(o);if("object"!=typeof r||null==r)return null;return(0,t.parseEnabledConnectorsState)(r)}catch{return null}}let r=(0,e.i(491117).$)((e,r)=>{let i=t=>{e(t);var o=r().userId,i={enabledSlugs:r().enabledSlugs,acknowledgedSlugs:r().acknowledged
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,t])},238990,20987,684590,187930,e=
LOG:e.i(123164).NEXTJS_URLS.blog,DISCORD:"https://discord.gg/arena-ai",X_PLATFORM:"https://x.com/arena",GITHUB:"https://github.com/lmarena",LINKEDIN:"https://www.linkedin.com/company/arenaai/",YOUTUBE:"https://www.youtube.com/@ArenaAIOfficial"};e.s(["f",0,t])},433849,e=>{"use strict";var t
Please report this to https://github.com/markedjs/marked.`,e){let e="<p>An error occurred:</p><pre>"+dl(n.message+"",!0)+"</pre>";return t?Promise.resolve(e):e}if(t)return Promise.reject(n);throw n}}}
Provider");return e}])},505280,e=>{"use strict";var t=e.i(696057);e.s(["W",0,function(e,n){t.analytics.capture({action:"connector_connect_completed",params:{slug:e,outcome:n}})},"w",0,function(e){t.analytics.capture({action:"connector_connect_started",params:{slug:e}})},"x",0,function(e){
STATUS.CONNECTED,{connect:v,isPending:w}=(0,d.$)(),y=(0,u.o)(g),A=(0,u.o)(b),N=(0,u.o)(f),k=!x&&null!=_.data,I=(0,c.r)("connectors");return m[0]!==N||m[1]!==v||m[2]!==x||m[3]!==y||m[4]!==w||m[5]!==A||m[6]!==I?(e=x?(0,t.jsxs)("div",{className:"flex w-full items-center gap-2 px-3 py-2",child
["language_changed","translation_report_opened","survey sent"]),v=new Set(["chat_input_started","composer_mode_select","connector_prompt_clicked","edit_image_attach_result","edit_video_attach_result","homepage_cta_click","homepage_section_click","homepage_section_view","model_selected","m
[13]=o,d[14]=l):l=d[14],l}function C(){let e,r,a,i,o,l=(0,n.c)(13),{isCodingSession:d}=(0,v.F)(),u=(0,M.f)(),p=(0,c.r)("connectors.github");return l[0]!==p?(e=p("togglePanel"),l[0]=p,l[1]=e):e=l[1],l[2]!==p?(r=p("togglePanel"),l[2]=p,l[3]=r):r=l[3],l[4]!==d||l[5]!==r?(a=(0,t.jsx)(w.H,{labe
[2]!==u||c[3]!==d?(t=u===d?p:(0,a.d)(d),c[1]=p,c[2]=u,c[3]=d,c[4]=t):t=c[4];let i=t;c[5]!==i?(r=i.slice(0,n.MAX_ENABLED_CONNECTORS_PER_TURN),c[5]=i,c[6]=r):r=c[6],l=r}return l}],708846);var l=e.i(239961),c=e.i(820388);let d={agentic_chat_submit:3e4,chat_submit:15e3,review_feedback:15e3},u=
]!==B||h[11]!==b||h[12]!==U||h[13]!==T||h[14]!==P||h[15]!==H||h[16]!==X?(o=x?(0,t.jsxs)("div",{className:(0,y.c)("group/connector-row",N,H,b&&"cursor-not-allowed"),children:[(0,t.jsx)(A.E,{slug:r.FEATURED_CODING_GITHUB_SLUG,size:A.r,className:"shrink-0"}),(0,t.jsx)("span",{className:"text
],c}function S(e){return{detail:e.detail,problem_type:e.problem_type??null}}function C(){}function _(e){return e.dismissConnectorOverlays}function T(e){return e.clearConnecting}function A(e){return e.clearPendingLink}function L(){let e,i,n=(0,a.c)(4),r=(0,w.c)(E);return 0===r.length?null:
],i[2]===Symbol.for("react.memo_cache_sentinel")?(s=(0,t.jsx)(ed,{}),i[2]=s):s=i[2],i[3]!==e?(n=(0,t.jsx)(G.j,{section:"connectors",legacyTitle:e,children:s}),i[3]=e,i[4]=n):n=i[4],n):null},"DesktopSettingsPage",0,function(){let e,s,n,i=(0,r.c)(7),a=(0,f.r)("shell.settings"),l=(0,G.A)(),o=
]=E,d[10]=o):o=d[10];let $=o;d[11]!==u.slug?(s=e=>{(0,f.logBrowserError)("Merge embedded Link validation error",void 0,{connector_slug:u.slug,connector_flow:"link_validation",connector_link_validation_errors:e.map(S)})},d[11]=u.slug,d[12]=s):s=d[12];let N=s;d[13]!==p||d[14]!==h||d[15]!==u
]=e,m[17]=r,m[18]=a,m[19]=s,m[20]=o):o=m[20],o}return m[21]===Symbol.for("react.memo_cache_sentinel")?(r=(0,y.c)("group/connector-row",N),m[21]=r):r=m[21],m[22]!==h.slug?(a=(0,t.jsx)(A.E,{slug:h.slug,size:A.r,className:"shrink-0"}),m[22]=h.slug,m[23]=a):a=m[23],m[24]!==f.label?(i=(0,t.jsx
a.length))?e:r(e.charAt(1))?`${a}${e.slice(1)}`:`${a}${e}`}])},375602,e=>{"use strict";var t=e.i(313907);let n="https://accounts.google.com/gsi/client",r={"treatment-1":3e3,"treatment-2":1e4,"treatment-3":3e3,"treatment-4":3e3,"treatment-5":3e3},i=new Set(["about","auth","billing","debug","faq","ho
connector_auth_reject_reason:"origin_mismatch",messageOrigin:e.origin}));return}let a="string"==typeof e.data.connectorSlug?e.data.connectorSlug:null;if(!0!==e.data.success){null!=a&&((0,f.logBrowserError)("Connector OAuth callback reported failure",void 0,{connector_slug:a,conne
ctor_flow:"desktop_browser_open"}),(0,N.W)(e,"failed"),(0,h.f)(S("connectFailed"));return}(0,u.logBrowserInfo)("Connector connect opened Merge in the default browser from the desktop app",{connector_slug:e}),b.c.info(k("openedTitle"),{description:k("openedDescription")}),function(
dLabel=function(e){let t=p[e.slug];return t||f(e.slug,e.displayName)},n.buildViewAllConnectorsModalItems=function(e){let t=new Map((e??[]).map(e=>[e.slug,e.authStatus]));return[...s.map(([e,n])=>{let o=p[e]??n;return{slug:e,displayName:o,description:(0,r
e,onSettled:n,onError:M},a[5]=e,a[6]=n,a[7]=i):i=a[7],(0,r.f)(i)}function M(e){e instanceof d.r||(0,u.logBrowserError)("Connector account sync failed",e,{connector_flow:"sync_accounts"})}function U(){return q("/api/connectors/sync",F,{method:"POST"})}function H(e){return e.userId}let Q=nu
eady:b,error:y}=p(t);l[5]!==y||l[6]!==m?(n=()=>{null!=y&&((0,f.logBrowserError)("Merge embedded Link failed to load",y,{connector_link_reject_reason:"script_load_failed",connector_link_error_type:y.type,connector_link_error_message:y.message||null,connector_link_error_filename:y.filename|
ect({connectors:v.z.array(I)}),A=x.z.object({authUrl:w.z.string().url(),linkToken:w.z.string().min(1)}),L=x.z.object({success:C.z.literal(!0)});class B extends Error{construct
eneral","general"],["notifications","notifications"],["desktop","desktop"],["keyboard-shortcuts","desktop"],["connectors","connectors"],["offline-models","offlineModels"]]);e.s(["e",0,n,"a",0,l,"i",0,"settings-section","K",0,{general:"general",notifications:"notifications",deskto
ent){if(M.current=!0,h(u.linkToken),!e){(0,y.W)(u.slug,"exited"),p(u.slug),L().catch(C);return}k(),L().then(e=>{let t=e.connectors.some(e=>e.slug===u.slug&&"connected"===e.authStatus);(0,y.W)(u.slug,t?"connected":"failed")}).catch(()=>(0,y.W)(u.slug,"failed")).finally(()=>p(u.slug))}},d[0]
er(e=>"connected"===e.authStatus&&!t.has(e.slug)&&!d(e.slug)).sort((e,t)=>o(e.slug).localeCompare(o(t.slug)))}n.GENERIC_CONNECTOR_FALLBACK_ICON="mdi:connection";let p={google_drive:"Drive",google_docs:"Docs",google_calendar:"Calendar",google_slides:"Slides",google_sheets:"Sheets"}},333351
er(t=>`${(0,r.resolveConnectorExploreCardLabel)(t)} ${(0,i.getConnectorDescription)(t.slug,t.description)}`.toLowerCase().includes(e)),c[3]=y,c[4]=m,c[5]=a}else a=c[5];let x=a;if(0===x.length&&y.length>0&&null!=g){let e;return c[6]
every(e=>n.utm[e]===f[e])&&n.clicks.join(",")===m.join(",")))return null;let v=null!=y&&(y===c.hostname.toLowerCase()||"accounts.google.com"===y||s.some(e=>y===e||y.endsWith(`.${e}`))),I=v&&g?.search.includes("__cf_chl_")===!0;if(v)if(I&&_)l="challenge_obscured";else{if(null!=n)return null;l=I?"cha
ex w-full flex-col items-start gap-4 p-4";function k(e){let r,i,a,s,l,c,u,d=(0,n.c)(16),{sessionSurface:h}=e,g=(0,f.r)("connectors.exploreDialog");return d[0]!==g?(r=g("title"),d[0]=g,d[1]=r):r=d[1],d[2]!==r?(i=(0,t.jsx)(o.F,{className:"text-text-primary body-lg w-full overflow-hidden trun
e}`);return i.data}function z(e){return e.userId}let G=e=>(0,p.P)((0,n.f)({queryKey:[P,"catalog",e],queryFn:()=>q("/api/connectors",T),staleTime:3e5,refetchOnWindowFocus:!0,select:e=>e.connectors}));function D(e){return e.userId}function $(e){return e.userId}function K(){let e,n,i,a=(0,t.c
f.label||m[31]!==f.unusable||m[32]!==b?(s=f.unusable?(0,t.jsx)("button",{type:"button","aria-label":b("reconnectLabel",{connector:f.label}),disabled:f.isDisconnecting||f.isMintingLink||!f.authVerified,onClick:f.handleReconnect,className:"text-text-tertiary hover:text-text-primary shrink-0
fflineModels?"offlineModels":null:"notifications"===e?"notifications":"desktop"===e?t.isDesktopApp?"desktop":"general":"connectors"===e&&t.hasConnectors?"connectors":"general"},"R",0,function(){let e=(0,n.f)(),t=(0,a.f)();return!!e&&(!t||"function"==typeof(0,d.$)()?.onOpenSettings)},"W",0,
focus-visible:pointer-events-auto focus-visible:opacity-100 disabled:cursor-not-allowed disabled:opacity-50 group-hover/connector-row:pointer-events-auto group-hover/connector-row:opacity-100 [@media(hover:none)]:pointer-events-auto [@media(hover:none)]:opacity-100";function T(e){let r,a,
formFromUserAgent)(navigator.userAgent),timezone:Intl.DateTimeFormat().resolvedOptions().timeZone,...U.length>0?{enabledConnectors:U}:{},...e9?{modelId:e9}:{},...tt&&"automatic"!==ti?{harnessId:ti}:{}})})}catch(e){throw c("error"),e}finally{u?.(n)}return c(n.ok?"success":"error"),eo.Q.mile
gment,{children:[m,h]}),v[19]=m,v[20]=h,v[21]=f):f=v[21],f}e.s(["f",0,function(e){let r,i,s,o=(0,n.c)(10);if(o[0]!==e?({connectorsEnabled:r,...i}=e,o[0]=e,o[1]=r,o[2]=i):(r=o[1],i=o[2]),!r){let e,n,r;if(o[3]!==i){let{sessionSurface:t,...n}=i;e=n,o[3]=i,o[4]=e}else e=o[4];return o[5]===Symb
gth?{}:{has_connectors_enabled:!0,enabled_connector_count:e.length,enabled_connector_slugs:[...e]}}])},869505,e=>{"use strict";var t=e.i(753580);function n(e){return`agent-enabled-connectors:${e}`}function o(e){if(null==e)return null;try{let o=
href:A.NOTIFICATION_SETTINGS_ROUTE,icon:b.f},..._?[{id:"desktop",href:O.DESKTOP_SETTINGS_ROUTE,icon:v.f}]:[],...L?[{id:"connectors",href:P.e,icon:N.f}]:[],...C?[{id:"offlineModels",href:P.a,icon:j.f}]:[]].map(e=>u?(0,t.jsx)(a,{icon:e.icon,label:w(e.id),active:e.id===d,onClick:()=>u(e.id)},
i(461226),n=e.i(290155),r=e.i(130113);e.s(["f",0,function(){let e,i=(0,t.c)(3),{isCodingSession:o}=(0,n.F)(),a=(0,r.r)("connectors.github");return i[0]!==o||i[1]!==a?(e=a(o?"lockedInCodingSession":"lockedOutsideCodingSession"),i[0]=o,i[1]=a,i[2]=e):e=i[2],e}])},488309,77700,726021,e=>{"use
i(75134);function r(e){return e.ipCountry}e.s(["f",0,function(){let e,i=(0,t.c)(3),l=(0,o.x)(r),a=!0===(0,n.M)("disable-connectors-russia");return i[0]!==a||i[1]!==l?(e=a&&l?.toUpperCase()==="RU",i[0]=a,i[1]=l,i[2]=e):e=i[2],!e}])},317840,e=>{"use strict";var t=e.i(107249);e.s(["f",0,funct
i,s,o,l,d,u,p,m=(0,n.c)(55),{item:h}=e,f=(0,w.l)(h),b=(0,c.r)("connectors.row");if(!f.connected&&!f.unusable){let e,n,r,a,i,s,o;m[0]!==f.label||m[1]!==b?(e=b("connectLabel",{connector:f.label}),m[0]=f.label,m[1]=b,m[2]=e):e=m[2];let 
i=m[10],m[11]!==i?(s=(0,t.jsx)("span",{className:k,children:(0,t.jsx)("span",{className:"text-text-tertiary group-hover/connector-row:text-text-primary shrink-0 text-xs",children:i})}),m[11]=i,m[12]=s):s=m[12],m[13]!==f.handleConnect||m[14]!==f.isConnecting||m[15]!==f.isMintingLink||m[16]
i=o[12],i}function tv(e){let n,a,r,i,o,l,c,d,u,m,h,f,p=(0,s.c)(23),{onSelect:g,disabled:x}=e,b=void 0!==x&&x,_=(0,N.r)("connectors.promptSuggestions"),[y,S]=(0,k.useState)(!1),j=(0,th.r)();p[0]!==j?(n=()=>{j()},a=[j],p[0]=j,p[1]=n,p[2]=a):(n=p[1],a=p[2]),(0,k.useEffect)(n,a),p[3]===Symbol.
int overflow-hidden rounded-xl border px-4 py-1",children:(0,t.jsx)(l.c,{showAppIconBadge:!0})}),s[0]=e):e=s[0],e}e.s(["ConnectorSettingsPage",0,function(){let e,s,n,i=(0,r.c)(5),a=(0,f.r)("shell.settings"),l=(0,G.A)(),o=(0,G.b)();return(ec(!1!==l&&(!0!==l||o)?null:z.SETTINGS_ROUTE),!0===l
ion g(){let e=await w(),i={mediation:"required",identity:{context:"signin",mode:"active",providers:[{configURL:"https://accounts.google.com/gsi/fedcm/config/active.json",clientId:"899073161779-tneq1jnh66s8kfvckhedkhp8kvkj8lnp.apps.googleusercontent.com",nonce:e.hashed,fields:["name","email","pictur
ise(e=>{let r=t.onExternalOpenResult?.(t=>{r?.(),e(t)});window.location.assign(n)}));if(v(e),!i){(0,u.logBrowserError)("Connector connect could not open Merge in the default browser from the desktop app",new B("The desktop shell could not open the default browser"),{connector_slug:e,conne
iv",{className:"flex w-full flex-col",children:[o,l]}),h[21]=o,h[22]=l,h[23]=m):m=h[23],m}function D(e){return e.dismissConnectorOverlays}function R(e){return e.close}function L(e){return e.open}function O(e){return e.isOpen}var P=e.i(592498),G=e.i(838657);function z(e){let r,a,i,s,o,l,d=
jsx)(N.f,{}),"notifications"===U&&(0,t.jsx)(S.SettingsNotificationsPane,{}),"desktop"===U&&(0,t.jsx)(C.L,{settings:F}),"connectors"===U&&(0,t.jsx)(S.SettingsConnectorsPane,{}),"offlineModels"===U&&(0,t.jsx)(k.SettingsOfflineModelsPane,{})]}):null,j[16]=F,j[17]=U,j[18]=h):h=j[18];let q=h;if
l:{slug:e.slug,authStatus:e.authStatus}}function E(e,t){if(null!=e)try{window.localStorage.setItem(S(e),JSON.stringify({connectors:t}))}catch{}}var j=e.i(869505);let P="connectors",_=[P,"status"],O=y.z.enum(["connected","disconnected","unusable"]),R=x.z.object({slug:w.z.string(),authStatus
ll;let n=JSON.parse(t);if("object"!=typeof n||null==n)return null;let r=n.connectors;if(!Array.isArray(r))return null;return{connectors:r.map(k).filter(e=>null!=e)}}catch{return null}})(l)??void 0,staleTime:3e5,refetchOnWindowFocus:!0,select:e=
lug}function B(e){return"connected"===e.authStatus}function H(e){return e.clearConnecting}function F(e){return e.dismissConnectorOverlays}function D(e){return e.hydrated}function z(e){return e.syncConnected}let U=[],K=new Set;function V(){for(let e of K)e()}function W(e){return K.add(e),(
m[54],p}var S=e.i(869505),E=e.i(505134),M=e.i(558827);function j(){let e,r,a,i,o,l,d=(0,n.c)(15),u=(0,M.f)(),p=(0,c.r)("connectors.row");return d[0]!==p?(e=p("connectLabel",{connector:s.GITHUB_BRAND_NAME}),d[0]=p,d[1]=e):e=d[1],d[2]!==p?(r=p("connectLabel",{connector:s.GITHUB_BRAND_NAME}),
ma,description:o.z.string()})},777062,(e,t,n)=>{"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.GENERIC_CONNECTOR_FALLBACK_ICON=n.FEATURED_CONNECTOR_SLUGS=n.FEATURED_CODING_GITHUB_SLUG=void 0,n.isFeaturedCodingGithubSlug=d,n.getConnectorLabel=f,n.resolveConnectorExploreCar
nceof i}a.RunStatusUnavailableError=i},607925,(e,t,a)=>{"use strict";Object.defineProperty(a,"__esModule",{value:!0}),a.CONNECTOR_AUTH_MESSAGE_TYPE=void 0,a.CONNECTOR_AUTH_MESSAGE_TYPE="connector-auth"},143189,(e,t,a)=>{"use strict";Object.defineProperty(a,"__esModule",{value:!0}),a.terri
ncludes(t))];return r(i,e.acknowledgedSlugs)&&r(l,e.enabledSlugs)?e:{enabledSlugs:l,acknowledgedSlugs:i}},n.MAX_ENABLED_CONNECTORS_PER_TURN=50}]);
none disabled:opacity-50";function tx(e){let n,a,r,i,o,l,c=(0,s.c)(17),{suggestion:d,disabled:u,onClick:m}=e,h=(0,N.r)("connectors.promptSuggestions");return c[0]===Symbol.for("react.memo_cache_sentinel")?(n=(0,v.c)(to.c,tg),c[0]=n):n=c[0],c[1]!==m||c[2]!==d.id||c[3]!==d.slug?(a=e=>{(0,tu.
on"],["gmail","Gmail"],["linear","Linear"],["google_calendar","Google Calendar"]],a=new Set(i.map(([e])=>e));n.FEATURED_CONNECTOR_SLUGS=l.map(([e])=>e);let s=[...l,["google_slides","Google Slides"],["google_sheets","Google Sheets"],["dropbox","Dropbox"],["vercel","Vercel"],["supabase","Su
open}function ty(e){let n,a,r,i,o=(0,s.c)(13),{suggestion:l,onSelect:c,disabled:d}=e,u=l.slug;o[0]!==l.slug?(n=(0,ti.getConnectorLabel)(l.slug),o[0]=l.slug,o[1]=n):n=o[1],o[2]!==l.slug||o[3]!==n?(a={slug:u,displayName:n,description:"",authStatus:"disconnected"},o[2]=l.slug,o[3]=n,o[4]=a):
or(e){super(e),this.name="ConnectorRequestError"}}async function q(e,t,n){let r=await fetch(e,{credentials:"same-origin",...n});if(409===r.status&&(0,d.e)(r))throw new d.r(r.status);if(!r.ok)thro
or:n},p[13]=e,p[14]=n,p[15]=i):i=p[15];let O=(0,r.f)(i);p[16]!==O||p[17]!==x||p[18]!==y?(o=e=>{y?x("agent-mode-connector-connect"):((0,N.w)(e),O.mutate(e))},p[16]=O,p[17]=x,p[18]=y,p[19]=o):o=p[19];let R=o;return p[20]!==R||p[21]!==O.isPending?(s={connect:R,mutate:R,isPending:O.i
p:"desktop",connectors:"connectors",offlineModels:"offline-models"},"g",0,a,"j",0,function(e){return e===t.DESKTOP_SETTINGS_PATH||e.startsWith(`${t.DESKTOP_SETTINGS_PATH}/`)},"W",0,function(e){r
r(e=>"string"==typeof e):[]}])},570031,e=>{"use strict";var t=e.i(664063);let l="/settings/offline-models",n="/settings/connectors",a={general:t.DESKTOP_SETTINGS_PATH,notifications:t.NOTIFICATION_SETTINGS_PATH,desktop:t.DESKTOP_SETTINGS_TAB_PATH,connectors:n,offlineModels:l},o=new Map([["g
rError)("Connector link token request failed",e,{connector_slug:t,connector_flow:"link_token"}),(0,N.W)(t,"failed"),(0,h.f)(S("connectFailed"))},p[8]=v,p[9]=x,p[10]=S,p[11]=E,p[12]=n):n=p[12],p[13]!==e||p[14]!==n?(i={mutationFn:e,onErr
rubrics-v4":c(o.z.enum(["control","treatment-1"])),"agentic-rubrics-v5":c(o.z.enum(["control","treatment-1"])),"disable-connectors-russia":c(t.z.boolean())},f=n.z.object(d).parse({});e.s(["Q",0,f,"p",0,d,"k",0,function(e){return null!=e&&"control"!==e}],861544)},109485,11518,e=>{"use stric
sConnecting,c=f.isMintingLink,d=f.handleConnect;return m[3]===Symbol.for("react.memo_cache_sentinel")?(n=(0,y.c)("group/connector-row text-start disabled:cursor-not-allowed disabled:opacity-50",N),m[3]=n):n=m[3],m[4]!==h.slug?(r=(0,t.jsx)(A.E,{slug:h.slug,size:A.r,className:"shrink-0"}),m
size:"md",ariaLabel:X("github.togglePanel")})]})]}):b?(0,t.jsxs)("div",{"aria-disabled":"true",className:(0,y.c)("group/connector-row cursor-not-allowed",N,H),children:[(0,t.jsx)(A.E,{slug:r.FEATURED_CODING_GITHUB_SLUG,size:A.r,className:"shrink-0"}),(0,t.jsx)("span",{className:"text-text
stringify(i))}catch{}};return{enabledSlugs:[],acknowledgedSlugs:[],userId:null,hydrated:!1,overlayDismissNonce:0,dismissConnectorOverlays:()=>e({overlayDismissNonce:r().overlayDismissNonce+1}),connectingSlugs:[],markConnecting:t=>{r().connectingSlugs.includes(t)||e({connectingSlugs:[...r(
t i,s,l,c,u,d=(0,n.c)(18),{label:f,enabled:p,onToggle:m,size:b,ariaLabel:y,disabled:x}=e,w=void 0===b?"sm":b,v=(0,a.r)("connectors.row");d[0]!==y||d[1]!==f||d[2]!==v?(i=y??v("toggleLabel",{connector:f}),d[0]=y,d[1]=f,d[2]=v,d[3]=i):i=d[3];let C=h[w],N=x&&"cursor-not-allowed opacity-50";d[4
t.analytics.capture({action:"connector_disconnected",params:{slug:e}})},"R",0,function(){t.analytics.capture({action:"connector_explore_opened",params:{}})},"E",0,function(){t.analytics.capture({action:"connector_menu_opened",params:{}})},"m",0,function(e,n){t.analytics.capture({action:
ta,s=c,g=(0,n.c)(4),_=s?.includeFeaturedCodingGithub,x=(0,H.M)(),g[0]!==x.data||g[1]!==_||g[2]!==i?(b=(0,r.buildFeaturedConnectorMenuItems)(i,{includeFeaturedCodingGithub:_},x.data),g[0]=x.data,g[1]=_,g[2]=i,g[3]=b):b=g[3],b),{exploreOpen:N,setExploreOpen:k}=function(){let e,t,r,a,i,s=(0,
tartLink}function V(e){return e.clearConnecting}function J(e){return e.markConnecting}async function Y(e){await q(`/api/connectors/${encodeURIComponent(e)}`,L,{method:"DELETE"})}e.s(["L",0,P,"N",0,function(){let e,n,i,o,s,p=(0,t.c)(23),y=(0,g.x)(g.k),{setLocation:x}=(0,a.useLoginModal)(),w
window.location.search).get("settings"))??(0,_.W)(W);if(null===e)return void H(null);let t=(0,I.e)(e,{isDesktopApp:P,hasConnectors:F,hasOfflineModels:B});if(q(),null===t)return;let n=_.g[t];$!==n&&U.push(n)},f=[G,q,F,z,B,P,A,X,$,U,H,W],M[12]=G,M[13]=q,M[14]=F,M[15]=z,M[16]=B,M[17]=P,M[18]=
x-col",children:[(0,t.jsx)(es.f,{}),D?(0,t.jsx)(tS.f,{}):null,e$?(0,t.jsx)(en.f,{header:(0,t.jsx)(el.f,{inHomepage:!0}),connectorsEnabled:D,hero:sI}):(0,t.jsxs)(t.Fragment,{children:[(0,t.jsx)("div",{className:"md:absolute md:inset-x-0 md:top-0 md:z-20",children:(0,t.jsx)(el.f,{inHomepage:
z),c=(0,s.a)()&&(e?.enabled??!0);if(a[0]!==l)r=(0,p.P)((0,n.f)({queryKey:[..._,l],queryFn:async()=>{let e=await q("/api/connectors/status",F);return E(l,e.connectors),e},placeholderData:()=>(function(e){if(null==e)return null;try{let t=window.localStorage.getItem(S(e));if(null==t)return nu
{(0,N.W)(t,"failed"),(0,d.m)(),b.c.info(E("message"));return}if(e instanceof c.P&&401===e.status){(0,u.logBrowserInfo)("Connector link token request needs a sign-in",{connector_slug:t,connector_flow:"link_token"}),(0,N.W)(t,"failed"),x("agent-mode-connector-connect");return}(0,u.logBrowse
|null,connector_link_browser_online:"u"<typeof navigator?null:navigator.onLine}),m())},r=[y,m],l[5]=y,l[6]=m,l[7]=n,l[8]=r):(n=l[7],r=l[8]),(0,i.useEffect)(n,r);let v=(0,i.use
```

## Connector hand-off / window.open references
```text
(),displayName:w.z.string(),description:w.z.string(),logoUrl:w.z.string().url().optional(),authStatus:O}),T=x.z.object({connectors:v.z.array(I)}),A=x.z.object({authUrl:w.z.string().url(),linkToken:w.z.string().min(1)}),L=x.z.object({success:C.z.literal(!0)});class B extends Error{constructor(e){super(e),this.name="ConnectorRequestError"}}async function q(e,t,n){let
,function(){let e,n,i=(0,t.c)(3),o=(0,f.a)();return i[0]===Symbol.for("react.memo_cache_sentinel")?(e=(0,b.P)((0,a.f)({queryKey:[E,"connection"],queryFn:()=>j("/api/coding/github/connection",r.CodingGithubConnectionSchema),staleTime:3e5})),i[0]=e):e=i[0],i[1]!==o?(n={...e,enabled:o},i[1]=o,i[2]=n):n=i[2],(0,c.f)(n)},"o",0,function(){let e,n,i,a,l,c,u=(0,t.c)(11),d=(0,f
0,function(e){let r,o,a=(0,t.c)(5),l=(0,g.x)(z),c=(0,s.a)()&&(e?.enabled??!0);if(a[0]!==l)r=(0,p.P)((0,n.f)({queryKey:[..._,l],queryFn:async()=>{let e=await q("/api/connectors/status",F);return E(l,e.connectors),e},placeholderData:()=>(function(e){if(null==e)return null;try{let t=window.localStorage.getItem(S(e));if(null==t)return null;let n=JSON.parse(t);if("object"!=type
;eq(async()=>{let t,s=()=>{};eo.Q.milestone(h,"create_request_started");let c=eo.Q.startPhase(h,"create_request"),d=eo.Q.sendTiming(h);try{if(t=await (0,t1.f)("/api/coding-agent/sessions",{method:"POST",headers:{"Content-Type":"application/json"},credentials:"same-origin",body:JSON.stringify({repoId:eE,repoOwner:o,repoName:l,baseBranch:tc,message:f,...x.length>0?{uploa
TED&&S.getState().open()},s[2]=c,s[3]=o):o=s[3],s[4]!==i||s[5]!==o?(a={mutationFn:i,onSuccess:o},s[4]=i,s[5]=o,s[6]=a):a=s[6],(0,l.f)(a)}function R(){return O("/api/coding/github/connect/start")}async function F(){let e=await fetch("/api/coding/github/disconnect",{method:"POST",credentials:"same-origin"});if(!e.ok)throw new n.CodingAgentRequestError(`Disconnect failed 
[7],(0,r.f)(i)}function M(e){e instanceof d.r||(0,u.logBrowserError)("Connector account sync failed",e,{connector_flow:"sync_accounts"})}function U(){return q("/api/connectors/sync",F,{method:"POST"})}function H(e){return e.userId}let Q=null;function W(e){return e.startLink}function V(e){return e.clearConnecting}function J(e){return e.markConnecting}async function Y(e){awa
_sentinel")?(e=(0,b.P)((0,o.f)({queryKey:[E,"repos"],queryFn:({pageParam:e})=>{let t;return j((t=new URLSearchParams({limit:String(100)}),e&&t.set("cursor",e),`/api/coding/github/repos?${t.toString()}`),r.CodingGithubReposResponseSchema)},initialPageParam:void 0,getNextPageParam:e=>e.hasNextPage?e.nextCursor??void 0:void 0,staleTime:3e5,retry:!1})),u[0]=e):e=u[0],u[1]!
ailed to open",t,{flow:e?.type??"home",status:t instanceof N.P?t.status:void 0}),u(!0),s(null)}},i[0]=e):e=i[0];let p=e,m=(0,c.d)();i[1]!==m?(t=async()=>{let e=window.open("about:blank","_blank");e&&(e.opener=null),s("home"),u(!1);try{let t=await (0,L.e)();if(e){let n;e.location.href=t,eu?.(),n=()=>{(()=>{m.fetchQuery({...(0,L.Q)({fresh:!0}),staleTime:0}).catch(em)})()
am:t})=>{let n;return null==e?{branches:[],nextCursor:null,hasNextPage:!1}:j((n=new URLSearchParams({repoId:String(e),limit:String(100)}),t&&n.set("cursor",t),`/api/coding/github/branches?${n.toString()}`),r.CodingGithubBranchesResponseSchema)},initialPageParam:void 0,getNextPageParam:e=>e.hasNextPage?e.nextCursor??void 0:void 0,enabled:null!=e,staleTime:3e5})),w[0]=e,
it q(`/api/connectors/${encodeURIComponent(e)}`,L,{method:"DELETE"})}e.s(["L",0,P,"N",0,function(){let e,n,i,o,s,p=(0,t.c)(23),y=(0,g.x)(g.k),{setLocation:x}=(0,a.useLoginModal)(),w=(0,j.c)(J),v=(0,j.c)(V),C=(0,j.c)(W),S=
nnect"),E=(0,m.r)("shell.deploymentRefresh"),P=(0,l.f)(),_=K();p[0]!==v||p[1]!==P||p[2]!==w||p[3]!==C||p[4]!==_||p[5]!==S||p[6]!==k?(e=async e=>{let t;w(e);let{authUrl:n,linkToken:r}=await q(`/api/connectors/${encodeURIComponent(e)}/link-token`,A,{method:"POST"});if(!P)return void C({slug:e,linkToken:r});let i=await (t=(0,f.$)(),"function"!=typeof t?.onExternalOpen
ogle/popup-complete","D",0,function(){let e=Math.max(0,window.screenX+(window.outerWidth-500)/2),i=Math.max(0,window.screenY+(window.outerHeight-650)/2);return window.open("about:blank","arena-google-sign-in",`popup,width=500,height=650,left=${e},top=${i}`)},"E",0,function(e){return new Promise(i=>{let r=new BroadcastChannel("arena-google-sign-in-popup"),n=()=>{clearIn
on failed. Please try again.","failed"):new n.GithubOAuthError("GitHub connection failed","failedWithoutReason")))};if(window.addEventListener("message",c),!(i=window.open(t,"github-oauth"))){l(),r(new n.GithubOAuthError("Couldn't open GitHub. Allow pop-ups for this site and try again.","popupBlocked"));return}o=setInterval(()=>{(!i||i.closed)&&setTimeout(()=>{s(()=>e(
ss)throw new B(`Unexpected response shape: ${e}`);return i.data}function z(e){return e.userId}let G=e=>(0,p.P)((0,n.f)({queryKey:[P,"catalog",e],queryFn:()=>q("/api/connectors",T),staleTime:3e5,refetchOnWindowFocus:!0,select:e=>e.connectors}));function D(e){return e.userId}function $(e){return e.userId}function K(){let e,n,i,a=(0,t.c)(8),s=(0,o.d)(),l=(0,g.x)(H);return a[0
tor.commands.extendMarkRange(t.type.name)),t.openOnClick){var s,l;let n=oC(e.state,t.type.name),r=null!=(s=i.href)?s:n.href,a=null!=(l=i.target)?l:n.target;r&&(window.open(r,a),o=!0)}return o}}}))),this.options.linkOnPaste&&r.push((n={editor:this.editor,defaultProtocol:this.options.defaultProtocol,type:this.type,shouldAutoLink:this.options.shouldAutoLink},new e4({key:n
y",0,function(){let e,n,i=(0,t.c)(3),o=(0,f.a)();return i[0]===Symbol.for("react.memo_cache_sentinel")?(e=(0,b.P)((0,a.f)({queryKey:[E,"status"],queryFn:()=>j("/api/coding/github/status",r.CodingGithubStatusResponseSchema),staleTime:3e5})),i[0]=e):e=i[0],i[1]!==o?(n={...e,enabled:o},i[1]=o,i[2]=n):n=i[2],(0,c.f)(n)},"H",0,function(){return O("/api/coding/github/connect
scripts discovered: 60, fetched: 60
```

## First-party API route literals
```text
"/api/"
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
"/leaderboard/agent/work/visual-arts-design"
"/leaderboard/code/webdev/reference-based-design"
"/leaderboard/image-edit/commercial-design"
"/leaderboard/image-edit/multi-image-edit/commercial-design"
"/leaderboard/image/image-edit/multi-image-commercial-design"
"/leaderboard/image/image-edit/single-image-commercial-design"
"/leaderboard/image/text-to-image/commercial-design"
"/leaderboard/text-to-image/commercial-design"
"/nextjs-api"
"/nextjs-api/"
"/nextjs-api/auto-modality"
"/nextjs-api/autoeval/release-banner"
"/nextjs-api/model-catalog"
"/nextjs-api/resend-verification"
"/nextjs-api/reset-password/change"
"/nextjs-api/reset-password/confirm"
"/nextjs-api/reset-password/request"
"/nextjs-api/sign-in/email"
"/nextjs-api/sign-in/google/one-tap"
"/nextjs-api/sign-in/google/popup-complete"
"/nextjs-api/sign-out"
"/nextjs-api/sign-up/magic-link"
"/nextjs-api/stream/create-chat"
"/nextjs-api/stream/create-evaluation"
"/settings/connectors"
```
