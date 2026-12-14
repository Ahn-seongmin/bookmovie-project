Object.assign(I18N.ko, { navAdmin: '🛠 관리' });
Object.assign(I18N.en, { navAdmin: '🛠 Admin' });
Object.assign(I18N.ja, { navAdmin: '🛠 管理' });

// 관리자일 때만 "관리" 탭(관리자 페이지 링크)을 붙인다
(async function () {
    try {
        const res = await fetch('/members/me');
        if (!res.ok) return;
        const me = await res.json();
        if (me.role !== 'ADMIN') return;

        const link = document.createElement('a');
        link.href = '/admin.html';
        link.dataset.i18n = 'navAdmin';

        const tabs = document.querySelector('.tabs');
        if (tabs) {
            // 탭 줄이 있는 페이지 (내 기록장, 추천)
            link.className = 'tab';
            tabs.appendChild(link);
        } else {
            // 탭 줄이 없는 페이지 (관리자 페이지 등)는 예전처럼 오른쪽 위에 붙인다
            const box = document.querySelector('.user-box');
            if (!box) return;
            link.className = 'nav-link';
            box.insertBefore(link, box.firstChild);
        }
        applyI18n();
    } catch (e) {
        // 링크를 못 붙여도 화면은 그대로 사용
    }
})();