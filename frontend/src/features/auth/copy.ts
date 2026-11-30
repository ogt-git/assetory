/*
 * 가입 · 이메일 인증 · 비밀번호 재설정 문구 (03 §11 1단계 · S-11, FR-AU-01 · 08 · 09) — 화면 문구는 이 파일에만 둔다.
 * 서버 오류 문구는 응답 message를 그대로 쓰고, 여기 문구는 안내 · 버튼 · 기본값(fallback)이다.
 */

/**
 * 약관 동의 버전 (작업 11 D2) — 서버는 값을 검사하지 않고 users.terms_version에 저장만 한다.
 * 데모 계정 시드와 같은 값: backend src/test/.../fake/DemoDataSeeder.TERMS_VERSION.
 * 약관 본문은 아직 없다(시연용) — 본문 · 버전 관리가 생기면 서버 설정으로 옮긴다
 */
export const TERMS_VERSION = '2026-10'
export const TERMS_AGREE = '서비스 이용약관 · 개인정보 처리방침에 동의합니다'
export const TERMS_DEMO_NOTE = '시연용 — 약관 본문 미작성(동의 버전만 저장)'

/** 인증코드 (FR-AU-08 · 09) */
export const CODE_LENGTH = 6
export const RESEND_COOLDOWN_SECONDS = 60
export const CODE_VALID_NOTE =
  '인증코드는 5분 동안 유효해요. 5번 틀리면 다시 받아야 해요.'
export const REQUEST_CODE = '인증코드 받기'
export const RESEND_CODE = '인증코드 다시 받기'
export function resendWait(seconds: number): string {
  return `${seconds}초 뒤에 다시 받을 수 있어요`
}
export const CODE_SENT = '인증코드를 보냈어요. 메일함을 확인해 주세요.'
export const CODE_LABEL = '인증코드 6자리'
export const CONFIRM_CODE = '확인'
export const CHANGE_EMAIL = '이메일 다시 입력'

/** 공통 입력 */
export const EMAIL_LABEL = '이메일'
export const NICKNAME_LABEL = '닉네임'
export const NICKNAME_MAX = 30
export const PASSWORD_LABEL = '비밀번호'
export const NEW_PASSWORD_LABEL = '새 비밀번호'
export const PASSWORD_CONFIRM_LABEL = '비밀번호 확인'
export const PASSWORD_MISMATCH = '비밀번호 확인이 일치하지 않아요.'
export const PASSWORD_RULE_NOTE =
  '8~64자, 영문 · 숫자 · 특수문자를 모두 넣어 주세요. 한글 · 이모지는 글자당 여러 바이트라 64자보다 짧아도 쓸 수 없을 수 있어요.'
export const REQUIRED_MISSING = '필수 항목을 모두 입력해 주세요.'

/** 가입 (03 §11 1단계) */
export const SIGNUP_TITLE = '회원가입'
export const SIGNUP_STEPS = [
  '이메일 인증',
  '인증코드 확인',
  '정보 입력',
] as const
export const SIGNUP_SUBMIT = '가입하기'
export const SIGNUP_SUBMITTING = '가입하는 중…'
export const SIGNUP_FAILED = '가입하지 못했어요. 잠시 후 다시 시도해 주세요.'
export const CODE_REQUEST_FAILED =
  '인증코드를 보내지 못했어요. 잠시 후 다시 시도해 주세요.'
export const CODE_CONFIRM_FAILED =
  '인증코드를 확인하지 못했어요. 잠시 후 다시 시도해 주세요.'
/** 가입은 됐는데 자동 로그인만 실패 — 로그인 화면 안내(D3). 다시 가입하지 않게 한다 */
export const SIGNUP_DONE_LOGIN_NEEDED = '가입은 완료됐어요. 로그인해 주세요.'
export const HAVE_ACCOUNT = '이미 계정이 있어요'

/** 비밀번호 재설정 (FR-AU-09) */
export const RESET_TITLE = '비밀번호 재설정'
export const RESET_STEPS = ['이메일 입력', '인증코드 · 새 비밀번호'] as const
/** 가입 여부와 관계없이 같은 안내(서버 문구와 같은 취지) */
export const RESET_CODE_SENT =
  '입력한 이메일로 가입된 계정이 있으면 인증코드를 보냈어요.'
export const RESET_SUBMIT = '비밀번호 변경'
export const RESET_SUBMITTING = '변경하는 중…'
export const RESET_FAILED =
  '비밀번호를 바꾸지 못했어요. 잠시 후 다시 시도해 주세요.'
/** 재설정 완료 — 로그인 화면 안내. 서버가 전 기기 세션을 폐기한다 */
export const RESET_DONE = '비밀번호를 바꿨어요. 모든 기기에서 로그아웃됐어요.'

/** 로그인 화면 링크 */
export const GO_SIGNUP = '회원가입'
export const FORGOT_PASSWORD = '비밀번호를 잊으셨나요?'
export const BACK_TO_LOGIN = '로그인으로'
