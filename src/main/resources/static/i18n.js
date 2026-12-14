const I18N = {
    ko: {
        appTitle: '📚🎬 내 기록장',
        pageTitleIndex: '내 독서·영화 기록',
        pageTitleLogin: '독서·영화 기록 - 로그인',
        logout: '로그아웃',
        nickFmt: '{name}님',

        // 로그인 페이지
        tabLogin: '로그인',
        tabSignup: '회원가입',
        nickname: '닉네임',
        nicknamePh: '30자 이내',
        email: '이메일',
        password: '비밀번호',
        submitLogin: '로그인',
        submitSignup: '가입하기',
        errEmailDup: '이미 사용 중인 이메일입니다.',
        errSignupInput: '입력값을 확인해주세요. (이메일 형식, 닉네임 필수)',
        errLogin: '이메일 또는 비밀번호가 틀렸습니다.',
        errServer: '서버에 연결할 수 없습니다.',

        // 목록 페이지
        'status.WISHLIST': '찜',
        'status.IN_PROGRESS': '진행 중',
        'status.DONE': '완료',
        statAvg: '평균 별점',
        addRecord: '+ 새 기록 추가',
        formNew: '새 기록 추가',
        formEdit: '기록 수정',
        type: '종류',
        'type.BOOK': '책',
        'type.MOVIE': '영화',
        status: '상태',
        'statusOpt.WISHLIST': '찜 (보고 싶음)',
        'statusOpt.IN_PROGRESS': '진행 중',
        'statusOpt.DONE': '완료',
        rating: '별점',
        title: '제목',
        creator: '저자 / 감독',
        consumedDate: '읽은/본 날짜',
        plannedDate: '예정일 (알림)',
        memo: '메모',
        cancel: '취소',
        submitNew: '등록',
        submitEdit: '수정 저장',
        filterAll: '전체',
        typeAll: '책+영화',
        searchPh: '제목, 저자/감독, 메모 검색',
        emptyAll: '아직 기록이 없어요. 위의 버튼으로 첫 기록을 추가해보세요!',
        emptyFiltered: '조건에 맞는 기록이 없어요.',
        errLoad: '서버에 연결할 수 없습니다. 서버가 켜져 있는지 확인해주세요.',
        errSave: '저장에 실패했어요. 입력값을 확인해주세요.',
        errStatus: '상태를 바꾸지 못했어요.',
        confirmDelete: '이 기록을 삭제할까요?',
        btnStart: '시작',
        btnFinish: '완료',
        btnFinishDo: '완료하기',
        btnEdit: '수정',
        btnDelete: '삭제',
        reminderTitle: '📅 예정일이 된 기록 {n}개',
        planned: '예정 {date}',
        'dday.today': '오늘',
        'dday.after': '{n}일 후',
        'dday.ago': '{n}일 지남'
    },

    en: {
        appTitle: '📚🎬 My Log',
        pageTitleIndex: 'My Book & Movie Log',
        pageTitleLogin: 'Book & Movie Log - Sign in',
        logout: 'Log out',
        nickFmt: '{name}',

        tabLogin: 'Log in',
        tabSignup: 'Sign up',
        nickname: 'Nickname',
        nicknamePh: 'Up to 30 characters',
        email: 'Email',
        password: 'Password',
        submitLogin: 'Log in',
        submitSignup: 'Create account',
        errEmailDup: 'This email is already in use.',
        errSignupInput: 'Please check your input. (A valid email and a nickname are required)',
        errLogin: 'Incorrect email or password.',
        errServer: 'Cannot connect to the server.',

        'status.WISHLIST': 'Wishlist',
        'status.IN_PROGRESS': 'In progress',
        'status.DONE': 'Done',
        statAvg: 'Avg. rating',
        addRecord: '+ Add record',
        formNew: 'Add a record',
        formEdit: 'Edit record',
        type: 'Type',
        'type.BOOK': 'Book',
        'type.MOVIE': 'Movie',
        status: 'Status',
        'statusOpt.WISHLIST': 'Wishlist (want to)',
        'statusOpt.IN_PROGRESS': 'In progress',
        'statusOpt.DONE': 'Done',
        rating: 'Rating',
        title: 'Title',
        creator: 'Author / Director',
        consumedDate: 'Date finished',
        plannedDate: 'Planned date (reminder)',
        memo: 'Notes',
        cancel: 'Cancel',
        submitNew: 'Add',
        submitEdit: 'Save changes',
        filterAll: 'All',
        typeAll: 'Books + Movies',
        searchPh: 'Search title, author/director, notes',
        emptyAll: 'No records yet. Add your first one with the button above!',
        emptyFiltered: 'No records match your filters.',
        errLoad: 'Cannot connect to the server. Please check that it is running.',
        errSave: 'Failed to save. Please check your input.',
        errStatus: 'Could not change the status.',
        confirmDelete: 'Delete this record?',
        btnStart: 'Start',
        btnFinish: 'Finish',
        btnFinishDo: 'Mark done',
        btnEdit: 'Edit',
        btnDelete: 'Delete',
        reminderTitle: '📅 {n} record(s) due',
        planned: 'Planned {date}',
        'dday.today': 'Today',
        'dday.after': 'in {n} day(s)',
        'dday.ago': '{n} day(s) overdue'
    },

    ja: {
        appTitle: '📚🎬 マイ記録帳',
        pageTitleIndex: 'マイ読書・映画記録',
        pageTitleLogin: '読書・映画記録 - ログイン',
        logout: 'ログアウト',
        nickFmt: '{name}さん',

        tabLogin: 'ログイン',
        tabSignup: '新規登録',
        nickname: 'ニックネーム',
        nicknamePh: '30文字以内',
        email: 'メールアドレス',
        password: 'パスワード',
        submitLogin: 'ログイン',
        submitSignup: '登録する',
        errEmailDup: 'このメールアドレスは既に使われています。',
        errSignupInput: '入力内容を確認してください。（メール形式とニックネームが必須です）',
        errLogin: 'メールアドレスまたはパスワードが違います。',
        errServer: 'サーバーに接続できません。',

        'status.WISHLIST': '気になる',
        'status.IN_PROGRESS': '進行中',
        'status.DONE': '完了',
        statAvg: '平均評価',
        addRecord: '+ 新しい記録',
        formNew: '新しい記録を追加',
        formEdit: '記録を編集',
        type: '種類',
        'type.BOOK': '本',
        'type.MOVIE': '映画',
        status: 'ステータス',
        'statusOpt.WISHLIST': '気になる（予定）',
        'statusOpt.IN_PROGRESS': '進行中',
        'statusOpt.DONE': '完了',
        rating: '評価',
        title: 'タイトル',
        creator: '著者 / 監督',
        consumedDate: '読んだ・観た日',
        plannedDate: '予定日（通知）',
        memo: 'メモ',
        cancel: 'キャンセル',
        submitNew: '登録',
        submitEdit: '変更を保存',
        filterAll: 'すべて',
        typeAll: '本＋映画',
        searchPh: 'タイトル・著者/監督・メモで検索',
        emptyAll: 'まだ記録がありません。上のボタンから最初の記録を追加しましょう！',
        emptyFiltered: '条件に合う記録がありません。',
        errLoad: 'サーバーに接続できません。サーバーが起動しているか確認してください。',
        errSave: '保存に失敗しました。入力内容を確認してください。',
        errStatus: 'ステータスを変更できませんでした。',
        confirmDelete: 'この記録を削除しますか？',
        btnStart: '開始',
        btnFinish: '完了',
        btnFinishDo: '完了にする',
        btnEdit: '編集',
        btnDelete: '削除',
        reminderTitle: '📅 予定日になった記録 {n}件',
        planned: '予定 {date}',
        'dday.today': '今日',
        'dday.after': '{n}日後',
        'dday.ago': '{n}日経過'
    }
};

function detectLang() {
    try {
        const saved = localStorage.getItem('lang');
        if (saved && I18N[saved]) return saved;
    } catch (e) { /* 저장소를 못 써도 계속 진행 */ }
    const nav = (navigator.language || 'ko').toLowerCase();
    if (nav.startsWith('ja')) return 'ja';
    if (nav.startsWith('en')) return 'en';
    return 'ko';
}

let LANG = detectLang();

// 번역 문장 가져오기. 예) t('dday.after', { n: 3 })
function t(key, params) {
    let s = (I18N[LANG] && I18N[LANG][key]) || I18N.ko[key] || key;
    if (params) {
        for (const k in params) s = s.split('{' + k + '}').join(params[k]);
    }
    return s;
}

// data-i18n, data-i18n-placeholder 가 붙은 요소의 글자를 바꾼다
function applyI18n() {
    document.documentElement.lang = LANG;
    document.querySelectorAll('[data-i18n]').forEach((el) => {
        el.textContent = t(el.dataset.i18n);
    });
    document.querySelectorAll('[data-i18n-placeholder]').forEach((el) => {
        el.placeholder = t(el.dataset.i18nPlaceholder);
    });
}

// 언어 선택창 연결. 언어를 바꾸면 onChange 가 호출된다
function initLangSelect(onChange) {
    const sel = document.getElementById('langSelect');
    sel.value = LANG;
    sel.onchange = () => {
        LANG = sel.value;
        try { localStorage.setItem('lang', LANG); } catch (e) { /* 무시 */ }
        applyI18n();
        if (onChange) onChange();
    };
    applyI18n();
}