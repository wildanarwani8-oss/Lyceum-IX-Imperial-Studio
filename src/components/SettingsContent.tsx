interface SettingsContentProps {
  darkMode: boolean;
  onToggleTheme: () => void;
}

export function SettingsContent({
  darkMode,
  onToggleTheme,
}: SettingsContentProps) {
  return (
    <div className="space-y-4">
      <h1 className="text-2xl font-bold text-[#1C2A40] dark:text-[#EAF0FA]">
        Pengaturan
      </h1>

      <div className="rounded-[18px] border border-[var(--lia-border)] bg-[#FFFFFF] p-4 sm:p-5 dark:bg-[#19263A]">
        <div className="flex items-center justify-between gap-4">
          <div>
            <div className="text-base font-bold text-[#1C2A40] dark:text-[#EAF0FA]">
              Tema tampilan
            </div>
            <div className="mt-0.5 text-xs text-[#1C2A40]/70 dark:text-[#EAF0FA]/70">
              {darkMode ? 'Mode gelap' : 'Mode terang'}
            </div>
          </div>

          <button
            type="button"
            role="switch"
            aria-checked={darkMode}
            aria-label="Tema tampilan"
            onClick={onToggleTheme}
            className={`relative inline-flex h-8 w-14 shrink-0 cursor-pointer items-center rounded-full border-2 border-transparent transition-colors duration-200 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#243B63] dark:focus-visible:outline-[#9DB9E8] ${
              darkMode ? 'bg-[#9DB9E8]' : 'bg-[#243B63]/25'
            }`}
          >
            <span
              aria-hidden="true"
              className={`pointer-events-none inline-block h-6 w-6 rounded-full bg-white shadow-sm transition-transform duration-200 dark:bg-[#10213B] ${
                darkMode ? 'translate-x-6' : 'translate-x-0.5'
              }`}
            />
          </button>
        </div>
      </div>

      <p className="whitespace-pre-line text-sm leading-relaxed text-[#1C2A40]/65 dark:text-[#EAF0FA]/65">
        {'LYCEUM | IX FABER LUDENS Renaissance\nVersi fondasi 0.1.0'}
      </p>
    </div>
  );
}
