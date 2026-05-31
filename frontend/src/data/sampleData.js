/**
 * 샘플 데이터 - API 연동 전 UI 확인용
 * 실제 서비스에서는 API 호출로 대체
 */

export const sampleVideos = [
  {
    id: 1,
    title: '인셉션',
    directors: '크리스토퍼 놀란',
    summary: '꿈 속의 꿈을 통해 생각을 심는 특수 요원의 이야기',
    overview:
      '돔 코브는 사람의 꿈에 침투하여 잠재의식 속 비밀을 훔치는 특수한 기술을 가진 도둑이다. 그의 능력은 기업 스파이 세계에서 최고로 인정받지만, 동시에 사랑하는 모든 것을 잃게 만들었다. 마지막 기회를 얻은 코브는 불가능에 가까운 임무를 맡게 된다. 생각을 훔치는 것이 아니라, 아예 심어야 하는 "인셉션"이라는 작업이다. 완벽한 팀을 꾸려 꿈 속의 꿈, 그 깊은 곳으로 들어가지만 예측할 수 없는 위험이 그들을 기다린다.',
    ageRatings: '12세 이상 관람가',
    score: 9.2,
    mediaType: { videoType: 'MOVIE' },
    posterUrl: 'https://via.placeholder.com/300x450/1a1a2e/e94560?text=Inception',
    releaseYear: 2010,
    runtime: '148분',
    genre: 'SF, 액션, 스릴러',
    castActors: [
      { id: 1, name: '레오나르도 디카프리오', role: '돔 코브', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Leo', gender: { gender: 'MALE' } },
      { id: 2, name: '조셉 고든 레빗', role: '아서', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Joseph', gender: { gender: 'MALE' } },
      { id: 3, name: '엘렌 페이지', role: '아리아드네', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Ellen', gender: { gender: 'FEMALE' } },
      { id: 4, name: '톰 하디', role: '임스', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Tom', gender: { gender: 'MALE' } },
      { id: 5, name: '와타나베 켄', role: '사이토', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Ken', gender: { gender: 'MALE' } },
    ],
  },
  {
    id: 2,
    title: '기생충',
    directors: '봉준호',
    summary: '두 가족의 극단적인 계층 차이를 그린 블랙코미디',
    overview:
      '전원 백수인 기택 가족. 장남 기우에게 명문대생 친구가 고액 과외를 제안한다. 기우는 박 사장 집에 과외교사로 들어가게 되고, 기택 가족은 하나둘씩 박 사장 가정에 침투한다. 두 가족의 만남은 예상치 못한 사건으로 이어지며 걷잡을 수 없는 결말을 향해 달려간다. 빈부격차라는 사회적 주제를 유머와 스릴러의 완벽한 조합으로 그려낸 봉준호 감독의 대표작.',
    ageRatings: '15세 이상 관람가',
    score: 9.5,
    mediaType: { videoType: 'MOVIE' },
    posterUrl: 'https://via.placeholder.com/300x450/0f3460/e94560?text=Parasite',
    releaseYear: 2019,
    runtime: '132분',
    genre: '드라마, 스릴러, 코미디',
    castActors: [
      { id: 6, name: '송강호', role: '기택', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Song', gender: { gender: 'MALE' } },
      { id: 7, name: '이선균', role: '동익', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Lee', gender: { gender: 'MALE' } },
      { id: 8, name: '조여정', role: '연교', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Cho', gender: { gender: 'FEMALE' } },
      { id: 9, name: '최우식', role: '기우', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Choi', gender: { gender: 'MALE' } },
      { id: 10, name: '박소담', role: '기정', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Park', gender: { gender: 'FEMALE' } },
    ],
  },
  {
    id: 3,
    title: '이터널 선샤인',
    directors: '미셸 공드리',
    summary: '서로의 기억을 지운 연인의 가슴 아픈 사랑 이야기',
    overview:
      '조엘은 연인 클레멘타인이 자신의 기억을 모두 지웠다는 사실을 알게 된다. 충격을 받은 그는 자신도 같은 시술을 받기로 한다. 기억이 지워지는 과정에서 조엘은 클레멘타인과의 소중한 순간들을 다시 경험하게 되고, 점점 기억을 지우는 것을 후회하기 시작한다. 잠든 의식 속에서 기억을 지키려 고군분투하는 그의 여정은 사랑과 기억의 의미를 되묻는다.',
    ageRatings: '15세 이상 관람가',
    score: 8.8,
    mediaType: { videoType: 'MOVIE' },
    posterUrl: 'https://via.placeholder.com/300x450/533483/e94560?text=Eternal+Sunshine',
    releaseYear: 2004,
    runtime: '108분',
    genre: '로맨스, SF, 드라마',
    castActors: [
      { id: 11, name: '짐 캐리', role: '조엘 배리시', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Jim', gender: { gender: 'MALE' } },
      { id: 12, name: '케이트 윈슬렛', role: '클레멘타인', profile: 'https://via.placeholder.com/150x150/16213e/e94560?text=Kate', gender: { gender: 'FEMALE' } },
    ],
  },
  {
    id: 4,
    title: '브레이킹 배드',
    directors: '빈스 길리건',
    summary: '화학 교사가 마약왕으로 변해가는 충격적 변화',
    overview:
      '평범한 고등학교 화학 교사 월터 화이트는 말기 폐암 진단을 받는다. 가족의 미래를 위해 그는 전직 제자 제시 핑크만과 함께 메스암페타민 제조에 나선다. 뛰어난 화학 지식으로 최고 순도의 제품을 만들어내면서 마약 세계에서 두각을 나타내지만, 점점 더 깊은 범죄의 수렁에 빠져들게 된다. 선과 악의 경계가 무너지는 과정을 담은 역대 최고의 TV 시리즈.',
    ageRatings: '19세 이상 관람가',
    score: 9.7,
    mediaType: { videoType: 'TV' },
    posterUrl: 'https://via.placeholder.com/300x450/1a1a2e/00d2d3?text=Breaking+Bad',
    releaseYear: 2008,
    runtime: '시즌 5 (62편)',
    genre: '범죄, 드라마, 스릴러',
    castActors: [
      { id: 13, name: '브라이언 크랜스턴', role: '월터 화이트', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Bryan', gender: { gender: 'MALE' } },
      { id: 14, name: '아론 폴', role: '제시 핑크만', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Aaron', gender: { gender: 'MALE' } },
      { id: 15, name: '안나 건', role: '스카일러 화이트', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Anna', gender: { gender: 'FEMALE' } },
    ],
  },
  {
    id: 5,
    title: '주술회전',
    directors: '박성후',
    summary: '저주의 힘을 가진 고교생의 주술사 성장기',
    overview:
      '고교생 이타도리 유지는 어느 날 특급 저주 물체인 양면 스쿠나의 손가락을 삼키게 되면서 저주의 왕 스쿠나의 그릇이 된다. 주술고등전문학교에 입학한 유지는 동급생 후시구로 메구미, 쿠기사키 노바라와 함께 저주와 싸우며 성장해간다. 강력한 적들과의 전투, 동료들과의 유대, 그리고 주술 세계의 비밀이 점점 밝혀지는 다크 판타지 액션.',
    ageRatings: '15세 이상 관람가',
    score: 8.9,
    mediaType: { videoType: 'TV' },
    posterUrl: 'https://via.placeholder.com/300x450/0f3460/00d2d3?text=Jujutsu+Kaisen',
    releaseYear: 2020,
    runtime: '시즌 2 (47편)',
    genre: '애니메이션, 액션, 판타지',
    castActors: [
      { id: 16, name: '에노키 준야', role: '이타도리 유지', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Enoki', gender: { gender: 'MALE' } },
      { id: 17, name: '우치다 유마', role: '후시구로 메구미', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Uchida', gender: { gender: 'MALE' } },
      { id: 18, name: '세토 아사미', role: '쿠기사키 노바라', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Seto', gender: { gender: 'FEMALE' } },
      { id: 19, name: '나카무라 유이치', role: '고죠 사토루', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Nakamura', gender: { gender: 'MALE' } },
    ],
  },
  {
    id: 6,
    title: '인터스텔라',
    directors: '크리스토퍼 놀란',
    summary: '인류의 생존을 위해 우주로 떠나는 아버지의 여정',
    overview:
      '가까운 미래, 지구는 식량 위기로 멸망의 위기에 처한다. 전직 NASA 파일럿 쿠퍼는 인류가 살 수 있는 새로운 행성을 찾기 위해 우주로 떠난다. 웜홀을 통해 먼 은하계를 탐사하면서, 그는 시간의 상대성과 중력의 힘을 온몸으로 체험한다. 딸 머프와의 약속을 지키려는 아버지의 사랑이 시공간을 초월하여 인류를 구하는 열쇠가 된다.',
    ageRatings: '12세 이상 관람가',
    score: 9.4,
    mediaType: { videoType: 'MOVIE' },
    posterUrl: 'https://via.placeholder.com/300x450/533483/00d2d3?text=Interstellar',
    releaseYear: 2014,
    runtime: '169분',
    genre: 'SF, 드라마, 모험',
    castActors: [
      { id: 20, name: '매튜 매커너히', role: '쿠퍼', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Matthew', gender: { gender: 'MALE' } },
      { id: 21, name: '앤 해서웨이', role: '브랜드 박사', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Anne', gender: { gender: 'FEMALE' } },
      { id: 22, name: '제시카 차스테인', role: '머프 (성인)', profile: 'https://via.placeholder.com/150x150/16213e/00d2d3?text=Jessica', gender: { gender: 'FEMALE' } },
    ],
  },
];

export const sampleCategories = [
  { id: 'all', label: '전체' },
  { id: 'movie', label: '영화' },
  { id: 'tv', label: 'TV 프로그램' },
  { id: 'animation', label: '애니메이션' },
];

export function getVideoById(id) {
  return sampleVideos.find((v) => v.id === Number(id));
}

export function getVideosByType(type) {
  if (!type || type === 'all') return sampleVideos;
  if (type === 'movie') return sampleVideos.filter((v) => v.mediaType?.videoType === 'MOVIE');
  if (type === 'tv') return sampleVideos.filter((v) => v.mediaType?.videoType === 'TV');
  if (type === 'animation') return sampleVideos.filter((v) => v.genre?.includes('애니메이션'));
  return sampleVideos;
}

export function searchVideos(keyword) {
  const kw = keyword.toLowerCase();
  return sampleVideos.filter(
    (v) =>
      v.title.toLowerCase().includes(kw) ||
      v.directors.toLowerCase().includes(kw) ||
      v.summary.toLowerCase().includes(kw) ||
      v.castActors?.some((a) => a.name.toLowerCase().includes(kw))
  );
}

