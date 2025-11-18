export type CampaignStatus = 'DRAFT' | 'ACTIVE' | 'PAUSED' | 'ENDED';

export interface CampaignSummary {
  id: number;
  name: string;
  status: CampaignStatus;
  dailyBudget: number;
  spent: number;
  startAt: string | null;
  endAt: string | null;
}

